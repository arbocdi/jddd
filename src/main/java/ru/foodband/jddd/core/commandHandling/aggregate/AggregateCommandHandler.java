package ru.foodband.jddd.core.commandHandling.aggregate;

import ru.foodband.jddd.core.messages.command.AggregateCommand;
import ru.foodband.jddd.core.messages.result.AggregateCommandResult;

public interface AggregateCommandHandler {
    AggregateCommandResult<?> handle(AggregateCommand<?> command);
}
