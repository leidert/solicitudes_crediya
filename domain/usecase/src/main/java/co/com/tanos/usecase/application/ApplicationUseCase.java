package co.com.tanos.usecase.application;

import co.com.tanos.model.application.Application;
import co.com.tanos.model.application.gateways.ApplicationRepository;
import co.com.tanos.usecase.application.exceptions.ApplicationValidator;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ApplicationUseCase {

    public final ApplicationRepository applicationRepository;
    public final ApplicationValidator applicationValidator;

    public Mono<Application> applicationRegister(Application application){
        return Mono.just(application)
                .flatMap(applicationValidator::validateClientEmptyDni)
                .flatMap(applicationValidator::validateRequiredFields)
                .flatMap(applicationRepository::applicationRegister);
    }

    public Flux<Application> ejecutar(int page, int size, String filter) {
        return applicationRepository.listarPendientes(page, size, filter);
    }
}
