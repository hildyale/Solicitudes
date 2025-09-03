package co.com.pragma.usecase.user;

import co.com.pragma.model.exceptions.DomainException;
import co.com.pragma.model.loan.Loan;
import co.com.pragma.model.loan.gateways.LoanRepository;
import co.com.pragma.model.loantype.gateways.LoanTypeRepository;
import co.com.pragma.model.state.State;
import co.com.pragma.model.state.gateways.StateRepository;
import co.com.pragma.model.user.User;
import co.com.pragma.model.user.gateways.UserRepository;
import co.com.pragma.usecase.user.testdatabuilder.TestDataBuilderLoan;
import co.com.pragma.usecase.user.testdatabuilder.TestDataBuilderState;
import co.com.pragma.usecase.user.testdatabuilder.TestDataBuilderUser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class LoanUseCaseTest {

    private static final String FALTAN_CAMPOS_OBLIGATORIOS = "Required fields are missing";
    private static final String ERROR_AL_CREAR_LA_SOLICITUD = "Error al Crear la Solicitud";

    private final String dni = "C123";
    private final Loan loan = new TestDataBuilderLoan().userDni(dni).build();
    private final State state = new TestDataBuilderState().build();
    private final User user = new TestDataBuilderUser().build();

    @InjectMocks
    private LoanUseCase loanUseCase;

    @Mock
    private LoanRepository loanRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private LoanTypeRepository loanTypeRepository;

    @Mock
    private StateRepository stateRepository;

    @Test
    void createLoan() {
        when(loanRepository.createLoan(any(Loan.class))).thenReturn(Mono.just(loan));
        when(userRepository.findUserByDni(anyString())).thenReturn(Mono.just(user));
        when(loanTypeRepository.existsById(anyLong())).thenReturn(Mono.just(true));
        when(stateRepository.findByName(anyString())).thenReturn(Mono.just(state));

        Mono<Loan> result = loanUseCase.createLoan(loan);

        StepVerifier.create(result)
                .expectNextMatches(value -> value.getUserId().equals(user.getId()))
                .verifyComplete();
    }

    @Test
    void createLoanEmptyAmount() {
        Loan loan = new TestDataBuilderLoan().amount(null).build();

        Mono<Loan> result = loanUseCase.createLoan(loan);

        StepVerifier.create(result)
                .expectErrorMatches(throwable -> throwable instanceof DomainException &&
                        throwable.getMessage().equals(FALTAN_CAMPOS_OBLIGATORIOS))
                .verify();
    }

    @Test
    void createLoanEmptyTerm() {
        Loan loan = new TestDataBuilderLoan().term(null).build();

        Mono<Loan> result = loanUseCase.createLoan(loan);

        StepVerifier.create(result)
                .expectErrorMatches(throwable -> throwable instanceof DomainException &&
                        throwable.getMessage().equals(FALTAN_CAMPOS_OBLIGATORIOS))
                .verify();
    }

    @Test
    void createLoanEmptyUserDni() {
        Loan loan = new TestDataBuilderLoan().userDni(null).build();

        Mono<Loan> result = loanUseCase.createLoan(loan);

        StepVerifier.create(result)
                .expectErrorMatches(throwable -> throwable instanceof DomainException &&
                        throwable.getMessage().equals(FALTAN_CAMPOS_OBLIGATORIOS))
                .verify();
    }

    @Test
    void createLoanEmptyTypeId() {
        Loan loan = new TestDataBuilderLoan().typeId(null).build();

        Mono<Loan> result = loanUseCase.createLoan(loan);

        StepVerifier.create(result)
                .expectErrorMatches(throwable -> throwable instanceof DomainException &&
                        throwable.getMessage().equals(FALTAN_CAMPOS_OBLIGATORIOS))
                .verify();
    }

    @Test
    void createLoanTypeIdDoestExist() {
        when(userRepository.findUserByDni(anyString())).thenReturn(Mono.just(user));
        when(loanTypeRepository.existsById(anyLong())).thenReturn(Mono.just(false));
        when(stateRepository.findByName(anyString())).thenReturn(Mono.just(state));

        Mono<Loan> result = loanUseCase.createLoan(loan);

        StepVerifier.create(result)
                .expectErrorMatches(throwable -> throwable instanceof DomainException &&
                        throwable.getMessage().equals(ERROR_AL_CREAR_LA_SOLICITUD))
                .verify();
    }


}
