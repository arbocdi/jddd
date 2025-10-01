package ru.foodband.jddd.core.shutdown;

import ru.foodband.jddd.core.exception.DddException;

public class ShuttingDownException extends DddException {
    public ShuttingDownException() {
        super("Shutting down","shutting_down");
    }
}
