package co.com.pragma.r2dbc;

import co.com.pragma.model.state.State;
import co.com.pragma.r2dbc.entity.StateEntity;
import co.com.pragma.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Repository
public class StateRepositoryAdapter extends ReactiveAdapterOperations<State, StateEntity, Long, StateRepository>  implements co.com.pragma.model.state.gateways.StateRepository {


    public StateRepositoryAdapter(StateRepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, State.class/* change for domain model */));
    }

    @Override
    @Transactional
    public Mono<State> findByName(String name) {
        return repository.findByName(name).map(this::toEntity);
    }

}
