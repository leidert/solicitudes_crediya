package co.com.tanos.usecase.application.exceptions;

import co.com.tanos.model.application.Application;
import co.com.tanos.model.application.exceptions.ValidationException;
import co.com.tanos.model.application.gateways.UserClientRepository;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class ApplicationValidatorImpl implements ApplicationValidator {

    public final UserClientRepository userClientRepository;


    public ApplicationValidatorImpl( UserClientRepository userClientRepository) {
        this.userClientRepository = userClientRepository;
    }



    @Override
    public Mono<Application> validateRequiredFields(Application application) {
         return Mono.just(application)
                .flatMap(apl -> apl.getClientDni() == null || apl.getClientDni() <= 0
                        ? Mono.error(new ValidationException("el documento es obligatorio"))
                        : Mono.just(apl))
                 .flatMap(apl -> apl.getAmount() == null || apl.getAmount() <= 0
                         ? Mono.error(new ValidationException("monto es obligatorio"))
                         : Mono.just(apl))
                 .flatMap(apl ->  apl.getTerm() <= 0
                         ? Mono.error(new ValidationException("plazo es obligatorio"))
                         : Mono.just(apl))
                 .flatMap(apl ->  apl.getCreditType() == null || apl.getCreditType().toString().isBlank()
                         ? Mono.error(new ValidationException("tipo de credito es obligatorio"))
                         : Mono.just(apl));
    }

    @Override
    public Mono<Application> validateClientEmptyDni(Application application) {
        return userClientRepository.existeUser(application.getClientDni())
                .flatMap(exist -> {
                    if (!exist) {
                        return Mono.error(new ValidationException("El usuario no existe"));
                    }
                    // Aquí iría el save en el repo de solicitudes
                    return Mono.just(application);
                });

    }

}

