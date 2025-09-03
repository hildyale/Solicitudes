package co.com.pragma.r2dbc;

import co.com.pragma.model.loan.User;
import co.com.pragma.r2dbc.entity.LoanEntity;
import co.com.pragma.r2dbc.testdatabuilder.TestDataBuilderUser;
import co.com.pragma.r2dbc.testdatabuilder.TestDataBuilderUserEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.reactivecommons.utils.ObjectMapper;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoanRepositoryAdapterTest {
    // TODO: change four you own tests

    @InjectMocks
    LoanRepositoryAdapter repositoryAdapter;

    @Mock
    LoanRepository repository;

    @Mock
    ObjectMapper mapper;

    @Test
    void mustFindValueByDni() {
        LoanEntity loanEntity = new TestDataBuilderUserEntity().build();
        User user = new TestDataBuilderUser().build();
        when(repository.findByDni(anyString())).thenReturn(Mono.just(loanEntity));
        when(mapper.map(loanEntity, User.class)).thenReturn(user);

        Mono<User> result = repositoryAdapter.findByDni("c123");

        StepVerifier.create(result)
                .expectNextMatches(value -> value.getNombre().equals(loanEntity.getNombre()))
                .verifyComplete();
    }

    @Test
    void mustfindAll() {
        LoanEntity loanEntity = new TestDataBuilderUserEntity().build();
        User user = new TestDataBuilderUser().build();
        when(repository.findAll()).thenReturn(Flux.just(loanEntity));
        when(mapper.map(loanEntity, User.class)).thenReturn(user);

        Flux<User> result = repositoryAdapter.findAll();

        StepVerifier.create(result)
                .expectNextMatches(value -> value.getNombre().equals(loanEntity.getNombre()))
                .verifyComplete();
    }

    @Test
    void mustSaveValue() {
        LoanEntity loanEntity = new TestDataBuilderUserEntity().build();
        User user = new TestDataBuilderUser().build();
        when(repository.save(any(LoanEntity.class))).thenReturn(Mono.just(loanEntity));
        when(mapper.map(user, LoanEntity.class)).thenReturn(loanEntity);
        when(mapper.map(loanEntity, User.class)).thenReturn(user);

        Mono<User> result = repositoryAdapter.save(user);

        StepVerifier.create(result)
                .expectNextMatches(value -> value.getNombre().equals(loanEntity.getNombre()))
                .verifyComplete();
    }
}
