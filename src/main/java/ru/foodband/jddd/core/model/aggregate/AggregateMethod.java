package ru.foodband.jddd.core.model.aggregate;

import lombok.Getter;

import java.lang.reflect.Method;

@Getter
public class AggregateMethod {
    private final String methodName;
    private final Method method;
    private final Class<?>[] parameterTypes;

    public AggregateMethod(String methodName, Method method) {
        this.methodName = methodName;
        this.method = method;
        this.parameterTypes = method.getParameterTypes();
    }
}
