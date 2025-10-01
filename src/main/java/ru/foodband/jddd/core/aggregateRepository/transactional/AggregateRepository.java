package ru.foodband.jddd.core.aggregateRepository.transactional;

import ru.foodband.jddd.core.aggregate.AggregateBase;
import ru.foodband.jddd.core.model.aggregate.AggregateModel;

import java.util.Optional;

public interface AggregateRepository {
    void create(AggregateModel model, AggregateBase aggregate, Transaction transaction);

    Optional<AggregateBase> read(AggregateModel model, String id, Transaction transaction);

    void update(AggregateModel model, AggregateBase aggregate, Transaction transaction);

    void delete(AggregateModel model, AggregateBase aggregate, Transaction transaction);
}
