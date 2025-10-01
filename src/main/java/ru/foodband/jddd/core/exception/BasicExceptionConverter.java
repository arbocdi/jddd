package ru.foodband.jddd.core.exception;

import java.util.function.Function;

public class BasicExceptionConverter {
    public static DddException convert(Throwable throwable, Function<Throwable, DddException> errorResolver) {
        if (throwable instanceof DddException) return (DddException) throwable;
        if (throwable.getCause() != null) {
            return convert(throwable.getCause(), errorResolver);
        }
        return errorResolver.apply(throwable);
    }

}
