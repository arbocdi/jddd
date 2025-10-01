package ru.foodband.jddd.core.aggregateRepository.transactional;

public interface TransactionManager {
    Transaction start();

    void commit(Transaction t);

    void rollback(Transaction t);

}
