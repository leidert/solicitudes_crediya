package co.com.tanos.r2dbc.postgres_adacters.adacters;

import co.com.tanos.model.application.Application;
import co.com.tanos.r2dbc.helper.ReactiveAdapterOperations;
import co.com.tanos.r2dbc.postgres_adacters.entities.ApplicationEntity;
import co.com.tanos.model.application.gateways.ApplicationRepository;
import co.com.tanos.r2dbc.postgres_adacters.repositorys.ApplicationReactiveRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;


@Repository
public class ApplicationAdapter extends ReactiveAdapterOperations<Application, ApplicationEntity, Long, ApplicationReactiveRepository> implements ApplicationRepository {

    private final TransactionalOperator transactionalOperator;

    public ApplicationAdapter(ApplicationReactiveRepository repository, ObjectMapper mapper, TransactionalOperator transactionalOperator) {
        super(repository, mapper, d -> mapper.map(d, Application.class));
        this.transactionalOperator = transactionalOperator;
    }

    @Override
    public Mono<Application> applicationRegister(Application application) {
        return repository.save(toData(application)).map(this::toEntity)
                .as(transactionalOperator::transactional);
    }

    @Override
    public Flux<Application> listarPendientes(int page, int size, String filtro) {
        int offset = page * size;
        return repository.findPendientes(size, offset)
                .map(this::toEntity);
    }
    @Override
    public Flux<List<Application>> getAllApplication() {
        return null;
    }
}
