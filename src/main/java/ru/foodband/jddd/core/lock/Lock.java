package ru.foodband.jddd.core.lock;

import ru.foodband.jddd.core.model.aggregate.AggregateModel;

public interface Lock {
    String getId();

    AggregateModel getModel();
}
