package ru.foodband.jddd.core.aggregateManager;

public interface AggregateManager {
    <T extends DomainEvent> T on(AggregateCommand command);
}
