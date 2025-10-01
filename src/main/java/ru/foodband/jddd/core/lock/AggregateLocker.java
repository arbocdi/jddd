package ru.foodband.jddd.core.lock;

import ru.foodband.jddd.core.model.aggregate.AggregateModel;

public interface AggregateLocker {
    Lock lockForCreate(AggregateModel model, String id);
    Lock lockForUpdate(AggregateModel model, String id);
    void release(Lock lock);
}
