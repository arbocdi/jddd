package ru.foodband.jddd.core.cmd;

import ru.foodband.jddd.core.messages.command.AggregateCommand;
import ru.foodband.jddd.core.messages.result.AggregateCommandResult;

import java.util.Optional;

/**
 * Returns an old event if command was already executed
 */
public interface RepeatedCommandManager {
    Optional<AggregateCommandResult<?>> on(AggregateCommand<?> command);
}
