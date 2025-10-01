package ru.foodband.jddd.core.evt;

/**
 * Checks if Message was already processed
 */
public interface RepeatedMessageChecker {
    boolean wasProcessed(DomainMessage message);
}
