package ru.foodband.jddd.core.commandHandling.aggregate;

import ru.foodband.jddd.core.aggregate.AggregateBase;
import ru.foodband.jddd.core.commandHandling.CommandHandlerNotFoundException;
import ru.foodband.jddd.core.exception.BasicExceptionConverter;
import ru.foodband.jddd.core.exception.InfrastructureException;
import ru.foodband.jddd.core.messages.command.AggregateCommand;
import ru.foodband.jddd.core.model.aggregate.AggregateMethod;
import ru.foodband.jddd.core.model.aggregate.AggregateModel;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public class AggregateMethodInvoker {

    public Object invoke(AggregateCommand<?> command, AggregateModel model, AggregateBase aggregate) {
        AggregateMethod method = model.getMethod(command.getAddress().getMethod());
        if (method == null)
            throw new CommandHandlerNotFoundException(command.getAddress());
        try {
            Object[] parameters = Arrays.stream(method.getParameterTypes())
                    .map(parameterClass -> {
                                if (parameterClass == AggregateCommand.class) {
                                    return command;
                                } else if (parameterClass == command.getPayload().getClass()) {
                                    return command.getPayload();
                                } else {
                                    throw new InfrastructureException("Cant resolve parameter class = " + parameterClass.getName(), "parameter.unresolved");
                                }
                            }
                    ).toArray();
            return method.getMethod().invoke(aggregate, parameters);
        } catch (IllegalAccessException e) {
            throw new InfrastructureException(e);
        } catch (InvocationTargetException e) {
            throw BasicExceptionConverter.convert(e, throwable -> new InfrastructureException(e));
        }
    }
}
