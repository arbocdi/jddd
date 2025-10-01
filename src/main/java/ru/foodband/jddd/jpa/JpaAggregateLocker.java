package ru.foodband.jddd.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Component;
import ru.foodband.jddd.core.aggregate.AggregateBase;
import ru.foodband.jddd.core.lock.AggregateLocker;
import ru.foodband.jddd.core.lock.Lock;
import ru.foodband.jddd.core.lock.SimpleLock;
import ru.foodband.jddd.core.model.aggregate.AggregateModel;

@Component
@ConditionalOnMissingBean(AggregateLocker.class)
public class JpaAggregateLocker implements AggregateLocker {
    @Autowired
    private EntityManager entityManager;


    @Override
    public Lock lockForCreate(AggregateModel model, String id) {
        return new SimpleLock(id,model);
    }

    @Override
    public Lock lockForUpdate(AggregateModel model, String id) {
        AggregateBase aggregate = entityManager.find(model.getAggregateClass(), id, LockModeType.PESSIMISTIC_WRITE);
        return new SimpleLock(id, model);
    }

    @Override
    public void release(Lock lock) {

    }
}
