package ru.foodband.jddd.core.shutdown;

public interface ShutdownHook {
    boolean isShuttingDown();
    void checkShuttingDown();
}
