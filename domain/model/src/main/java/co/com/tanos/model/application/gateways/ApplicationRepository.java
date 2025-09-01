package co.com.tanos.model.application.gateways;

import co.com.tanos.model.application.Application;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface ApplicationRepository {
    public Mono<Application> applicationRegister(Application application);

    public Flux<List<Application>> getAllApplication();
}
