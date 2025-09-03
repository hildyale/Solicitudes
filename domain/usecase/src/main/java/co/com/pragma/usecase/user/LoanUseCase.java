package co.com.pragma.usecase.user;

import co.com.pragma.model.exceptions.DomainException;
import co.com.pragma.model.loan.Loan;
import co.com.pragma.model.loan.gateways.LoanRepository;
import co.com.pragma.model.loantype.gateways.LoanTypeRepository;
import co.com.pragma.model.state.State;
import co.com.pragma.model.state.gateways.StateRepository;
import co.com.pragma.model.user.User;
import co.com.pragma.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;

@RequiredArgsConstructor
public class LoanUseCase {

    private static final String DEFAULT_STATE = "Pendiente de revisión";
    private static final String ERROR_AL_CREAR_LA_SOLICITUD = "Error al Crear la Solicitud";

    private final LoanRepository loanRepository;
    private final LoanTypeRepository loanTypeRepository;
    private final StateRepository stateRepository;
    private final UserRepository userRepository;

    public Mono<Loan> createLoan(Loan loan){
        return loan.validateFieldsWhenCreating()
                .flatMap(ignore -> findUser(loan.getUserDni()))
                .doOnSuccess(user -> loan.setUserId(user.getId()))
                .flatMap(user -> validateTypeAndState(loan))
                .flatMap(result -> {
                    if(!result.getT1()){
                        return Mono.error(new DomainException(ERROR_AL_CREAR_LA_SOLICITUD));
                    }

                    State state = result.getT2();
                    loan.setStateId(state.getId());

                    return loanRepository.createLoan(loan)
                            .doOnSuccess(loanCreated -> loanCreated.setUserDni(loan.getUserDni()));
                });

    }

    private Mono<User> findUser(String dni){
        return userRepository.findUserByDni(dni);
    }

    private Mono<Tuple2<Boolean,State>> validateTypeAndState(Loan loan){
        Mono<Boolean> existType = loanTypeRepository.existsById(loan.getTypeId());
        Mono<State> findState = stateRepository.findByName(DEFAULT_STATE);
        return Mono.zip(existType, findState);
    }
}
