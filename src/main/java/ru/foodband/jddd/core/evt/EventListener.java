package ru.foodband.jddd.core.evt;

public interface EventListener {
    String getAggregateType();
    String getEventType();
    void on(DomainEvent event);
}
