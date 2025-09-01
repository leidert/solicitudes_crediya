package co.com.tanos.r2dbc.postgres_adacters.restconsumer;

import co.com.tanos.model.application.gateways.UserClientRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class UserClientAdacter implements UserClientRepository {

    private final WebClient webClient;

    public UserClientAdacter(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("http://localhost:8081/api/users").build();
    }

    @Override
    public Mono<Boolean> existeUser(Long dni) {
        return webClient.get()
                .uri("/{dni}", dni)
                .retrieve()
                .toBodilessEntity()
                .map(r -> true)
                .onErrorResume(e -> Mono.just(false));
    }
}
