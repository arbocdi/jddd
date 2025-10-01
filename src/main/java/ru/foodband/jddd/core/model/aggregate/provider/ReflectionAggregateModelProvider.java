package ru.foodband.jddd.core.model.aggregate.provider;

import org.reflections.Reflections;
import ru.foodband.jddd.core.aggregate.Aggregate;
import ru.foodband.jddd.core.aggregate.AggregateBase;
import ru.foodband.jddd.core.aggregate.AggregateCommandHandler;
import ru.foodband.jddd.core.exception.InfrastructureException;
import ru.foodband.jddd.core.model.aggregate.AggregateModel;
import ru.foodband.jddd.core.model.aggregate.AggregateModels;

import java.lang.reflect.Method;

public class ReflectionAggregateModelProvider implements AggregateModelProvider {
    private AggregateModels models;

    public void init() {
        models = new AggregateModels();
        Reflections reflections = new Reflections("ru.foodband");
        for (Class<? extends AggregateBase> clazz : reflections.getSubTypesOf(AggregateBase.class)) {
            Aggregate aggregate = clazz.getAnnotation(Aggregate.class);
            if (aggregate == null) {
                throw new InfrastructureException("Aggregate has no declaration, class=" + clazz.getName(), "aggregate_annotation.absent");
            }
            AggregateModel model = new AggregateModel(clazz, aggregate.context(), aggregate.subject());
            for (Method method : clazz.getMethods()) {
                AggregateCommandHandler commandHandler = method.getAnnotation(AggregateCommandHandler.class);
                if (commandHandler != null) {
                    model.addCommandHandlingMethod(commandHandler.method(), method);
                }
            }
        }
    }

    @Override
    public AggregateModels get() {
        return models;
    }
}
