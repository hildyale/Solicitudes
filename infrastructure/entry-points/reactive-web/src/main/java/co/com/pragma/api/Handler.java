package co.com.pragma.api;

import co.com.pragma.api.dto.LoanDto;
import co.com.pragma.api.mapper.ApplicationDtoMapper;
import co.com.pragma.model.loan.Loan;
import co.com.pragma.usecase.user.LoanUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {

    private final LoanUseCase loanUseCase;
    private final ApplicationDtoMapper applicationDtoMapper;


    public Mono<ServerResponse> listenCreateApplication(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(LoanDto.class)
                .flatMap(loanDto -> {
                           Loan loan = applicationDtoMapper.toModel(loanDto);
                           return loanUseCase.createLoan(loan);
                       })
                .flatMap(user -> ServerResponse.ok()
                                    .contentType(MediaType.APPLICATION_JSON)
                                    .bodyValue(applicationDtoMapper.toResponse(user)));
    }

}
