package co.com.tanos.r2dbc.postgres_adacters.repositorys;

import co.com.tanos.r2dbc.postgres_adacters.entities.ApplicationEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface ApplicationReactiveRepository extends ReactiveCrudRepository<ApplicationEntity, Long>, ReactiveQueryByExampleExecutor<ApplicationEntity> {

    @Query("SELECT * FROM solicitud " +
            "WHERE detalle_credito = 'PENDIENTE' " +
            "LIMIT $1 OFFSET $2")
    Flux<ApplicationEntity> findPendientes(int size, int offset);
}
