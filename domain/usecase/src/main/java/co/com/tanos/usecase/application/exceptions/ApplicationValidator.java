package co.com.tanos.usecase.application.exceptions;

import co.com.tanos.model.application.Application;
import reactor.core.publisher.Mono;

public interface ApplicationValidator {

    public Mono<Application> validateRequiredFields(Application application);
    public Mono<Application> validateClientEmptyDni(Application application);

}
