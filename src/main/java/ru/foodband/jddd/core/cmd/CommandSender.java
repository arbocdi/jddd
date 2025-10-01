package ru.foodband.jddd.core.cmd;

public interface CommandSender {
    <T extends DomainEvent> T send(AggregateCommand command) throws Exception;
}
