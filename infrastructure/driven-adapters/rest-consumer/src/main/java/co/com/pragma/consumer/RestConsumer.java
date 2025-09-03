package co.com.pragma.consumer;

import co.com.pragma.model.exceptions.UserNotFoundException;
import co.com.pragma.model.user.User;
import co.com.pragma.model.user.gateways.UserRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class RestConsumer implements UserRepository {

    private static final String USER_NOT_FOUND = "User not found";

    private final WebClient client;

    @CircuitBreaker(name = "testGet")
    @Override
    public Mono<User> findUserByDni(String dni) {
        return client
                .get()
                .uri("/" + dni)
                .retrieve()
                .bodyToMono(ObjectResponse.class)
                .onErrorResume(WebClientResponseException.class,
                        e -> Mono.error(new UserNotFoundException(USER_NOT_FOUND)))
                .map(this::transformResponse);
    }

    private User transformResponse(ObjectResponse response){
        log.info("User found {}", response.getId());
        User user = new User();
        user.setId(response.getId());
        return user;
    }
}
