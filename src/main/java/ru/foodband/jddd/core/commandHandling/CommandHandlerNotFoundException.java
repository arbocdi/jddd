package ru.foodband.jddd.core.commandHandling;

import ru.foodband.jddd.core.exception.BusinessException;
import ru.foodband.jddd.core.exception.DddException;
import ru.foodband.jddd.core.exception.ErrorCategory;
import ru.foodband.jddd.core.messages.address.AggregateAddress;

public class CommandHandlerNotFoundException extends BusinessException {
    public CommandHandlerNotFoundException(AggregateAddress address) {
        super("Command handler not found address:"+address,"command_handler.not_found");
    }
}
