package co.com.pragma.api;

import co.com.pragma.api.dto.LoanDto;
import co.com.pragma.api.mapper.ApplicationDtoMapper;
import co.com.pragma.api.mapper.ApplicationDtoMapperImpl;
import co.com.pragma.api.testdatabuilder.TestDataBuilderLoan;
import co.com.pragma.api.testdatabuilder.TestDataBuilderLoanDto;
import co.com.pragma.model.loan.Loan;
import co.com.pragma.usecase.user.LoanUseCase;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ContextConfiguration(classes = {ApplicationDtoMapperImpl.class, RouterRest.class, Handler.class})
@WebFluxTest
class RouterRestTest {

    public static final String USERS_PATH = "/api/v1/solicitud";

    private final String dni = "C123";
    private final Loan loan = new TestDataBuilderLoan().userDni(dni).build();
    private final LoanDto loanDto = new TestDataBuilderLoanDto().build();

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private LoanUseCase loanUseCase;

    @Autowired
    private ApplicationDtoMapper userMapper;

    @Test
    void listenCreateLoan() {
        when(loanUseCase.createLoan(any(Loan.class))).thenReturn(Mono.just(loan));

        webTestClient.post()
                .uri(USERS_PATH)
                .accept(MediaType.APPLICATION_JSON)
                .bodyValue(loanDto)
                .exchange()
                .expectStatus().isOk()
                .expectBody(LoanDto.class)
                .value(userResponse -> Assertions.assertThat(userResponse.getUserDni()).isEqualTo(dni));
    }
}
