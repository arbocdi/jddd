package ru.foodband.jddd.core.util;

import ru.foodband.jddd.core.aggregate.AggregateBase;

public interface AggregateInjector {
    void inject(AggregateBase aggregate);
}
