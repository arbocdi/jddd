package ru.foodband.jddd.core.model.aggregate;

import lombok.Getter;
import ru.foodband.jddd.core.aggregate.AggregateBase;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Getter
public class AggregateModel {
    private final Class<? extends AggregateBase> aggregateClass;
    private final String context;
    private final String subject;
    private final Map<String, AggregateMethod> methods = new HashMap<>();

    public AggregateModel(Class<? extends AggregateBase> aggregateClass, String context, String subject) {
        this.aggregateClass = aggregateClass;
        this.context = context;
        this.subject = subject;
    }

    public void addCommandHandlingMethod(String methodName, Method method) {
        AggregateMethod commandHandlingMethod = new AggregateMethod(methodName, method);
        methods.put(methodName, commandHandlingMethod);
    }

    public AggregateMethod getMethod(String method) {
        return methods.get(method);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AggregateModel that = (AggregateModel) o;
        return Objects.equals(context, that.context) && Objects.equals(subject, that.subject);
    }

    @Override
    public int hashCode() {
        return Objects.hash(context, subject);
    }
}
