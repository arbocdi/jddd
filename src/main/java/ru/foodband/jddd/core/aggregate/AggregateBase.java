package ru.foodband.jddd.core.aggregate;

public interface AggregateBase {
    String getId();
    long getVersion();
    long incrementAndGetVersion();
    boolean isDeleted();
    void delete();
}
