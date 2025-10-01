package ru.foodband.jddd.core.model.aggregate.provider;

import ru.foodband.jddd.core.model.aggregate.AggregateModels;

public interface AggregateModelProvider {
    AggregateModels get();
}
