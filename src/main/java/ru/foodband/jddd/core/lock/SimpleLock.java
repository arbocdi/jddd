package ru.foodband.jddd.core.lock;

import lombok.Getter;
import ru.foodband.jddd.core.model.aggregate.AggregateModel;

public class SimpleLock implements Lock {
    @Getter
    private final String id;
    @Getter
    private final AggregateModel model;

    public SimpleLock(String id, AggregateModel model) {
        this.id = id;
        this.model = model;
    }
}
