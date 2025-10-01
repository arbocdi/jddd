package ru.foodband.jddd.jpa;

import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Component;
import ru.foodband.jddd.core.aggregate.AggregateBase;
import ru.foodband.jddd.core.model.aggregate.AggregateModel;
import ru.foodband.jddd.core.aggregateRepository.transactional.AggregateRepository;

@Component
@ConditionalOnMissingBean(AggregateRepository.class)
public class JpaAggregateRepository implements AggregateRepository {
    @Autowired
    private EntityManager em;

    @Override
    public void create(AggregateModel model, AggregateBase aggregate) {
        em.persist(aggregate);
    }

    @Override
    public AggregateBase read(AggregateModel model, String id) {
        AggregateBase aggregateBase = em.find(model.getAggregateClass(), id);
        em.detach(aggregateBase);
        return aggregateBase;
    }

    @Override
    public void update(AggregateModel model, AggregateBase aggregate) {
        em.merge(model);
    }

    @Override
    public void delete(AggregateModel model, String id) {
        em.remove(em.find(model.getAggregateClass(),id));
    }
}
