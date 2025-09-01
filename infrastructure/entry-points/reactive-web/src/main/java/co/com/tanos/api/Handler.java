package co.com.tanos.api;

import co.com.tanos.model.application.Application;
import co.com.tanos.api.dto.ApplicationRequest;
import co.com.tanos.api.dto.ApplicationResponse;
import co.com.tanos.usecase.application.ApplicationUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {

private final ApplicationUseCase applicationUseCase;


    public Mono<ServerResponse> createApplication(ServerRequest request) {
        return request.bodyToMono(ApplicationRequest.class)
                .flatMap(applicationRequest -> {
                    Application application = Application.builder().clientDni(applicationRequest.dni()).amount(applicationRequest.amount())
                            .term(applicationRequest.term()).creditType(applicationRequest.creditType()).status(applicationRequest.status())
                            .detail(applicationRequest.detail()).build();
                    return applicationUseCase.applicationRegister(application);
                })
                .map(apl -> new ApplicationResponse(apl.getClientDni(), apl.getAmount(), apl.getTerm(), apl.getCreditType()))
                .flatMap(applicationResponse -> ServerResponse
                        .status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(applicationResponse));
    }


}
