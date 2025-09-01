package co.com.tanos.model.application.gateways;

import reactor.core.publisher.Mono;

public interface UserClientRepository {

    Mono<Boolean> existeUser(Long dni);
}
