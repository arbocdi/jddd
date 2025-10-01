package ru.foodband.jddd.core.commandHandling.aggregate;

import ru.foodband.jddd.core.aggregate.AggregateBase;
import ru.foodband.jddd.core.aggregateRepository.transactional.AggregateRepository;
import ru.foodband.jddd.core.aggregateRepository.transactional.Transaction;
import ru.foodband.jddd.core.aggregateRepository.transactional.TransactionManager;
import ru.foodband.jddd.core.cmd.RepeatedCommandManager;
import ru.foodband.jddd.core.commandHandling.CommandHandlerNotFoundException;
import ru.foodband.jddd.core.evt.MessagePublisher;
import ru.foodband.jddd.core.exception.BasicExceptionConverter;
import ru.foodband.jddd.core.exception.InfrastructureException;
import ru.foodband.jddd.core.messages.address.AggregateAddress;
import ru.foodband.jddd.core.messages.command.AggregateCommand;
import ru.foodband.jddd.core.messages.event.AggregateEvent;
import ru.foodband.jddd.core.messages.result.AggregateCommandResult;
import ru.foodband.jddd.core.model.aggregate.AggregateModel;
import ru.foodband.jddd.core.model.aggregate.provider.AggregateModelProvider;
import ru.foodband.jddd.core.shutdown.ShutdownHook;
import ru.foodband.jddd.core.shutdown.ShuttingDownException;
import ru.foodband.jddd.core.util.AggregateInjector;

import java.util.Optional;

public class TransactionalAggregateCommandHandler implements AggregateCommandHandler {
    private final ShutdownHook shutdownHook;
    private final RepeatedCommandManager repeatedCommandManager;
    private final AggregateModelProvider aggregateModelProvider;
    private final TransactionManager transactionManager;
    private final AggregateRepository aggregateRepository;
    private final AggregateInjector aggregateInjector;
    private final AggregateMethodInvoker aggregateMethodInvoker;
    private final MessagePublisher eventPublisher;

    public TransactionalAggregateCommandHandler(
            AggregateInjector aggregateInjector,
            ShutdownHook shutdownHook,
            RepeatedCommandManager repeatedCommandManager,
            AggregateModelProvider aggregateModelProvider,
            TransactionManager transactionManager,
            AggregateRepository aggregateRepository,
            AggregateMethodInvoker aggregateMethodInvoker,
            MessagePublisher eventPublisher) {
        this.aggregateInjector = aggregateInjector;
        this.shutdownHook = shutdownHook;
        this.repeatedCommandManager = repeatedCommandManager;
        this.aggregateModelProvider = aggregateModelProvider;
        this.transactionManager = transactionManager;
        this.aggregateRepository = aggregateRepository;
        this.aggregateMethodInvoker = aggregateMethodInvoker;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public AggregateCommandResult<?> handle(AggregateCommand<?> command) {
        if (shutdownHook.isShuttingDown()) throw new ShuttingDownException();

        Optional<AggregateCommandResult<?>> t = repeatedCommandManager.on(command);
        if (t.isPresent()) return t.get();

        AggregateModel model = aggregateModelProvider.get().getModel(command.getAddress().getContext(), command.getAddress().getSubject());
        if (model == null) throw new CommandHandlerNotFoundException(command.getAddress());

        Transaction transaction = null;
        try {
            transaction = transactionManager.start();
            AggregateBase aggregate = getAggregate(command, model, transaction);
            aggregateInjector.inject(aggregate);
            Object result = aggregateMethodInvoker.invoke(command, model, aggregate);
            long aggregateVersion = aggregate.incrementAndGetVersion();

            AggregateCommandResult<Object> commandResult = new AggregateCommandResult<>(command, aggregateVersion);
            commandResult.setPayload(result);
            AggregateEvent<Object> aggregateEvent = new AggregateEvent<>(command, aggregateVersion);
            aggregateEvent.setPayload(result);

            if (command.getAddress().getMethod().equals(AggregateAddress.CREATE_METHOD)) {
                aggregateRepository.create(model, aggregate, transaction);
            } else if (command.getAddress().getMethod().equals(AggregateAddress.DELETE_METHOD)) {
                aggregateRepository.delete(model, aggregate, transaction);
            } else aggregateRepository.update(model, aggregate, transaction);

            eventPublisher.publish(aggregateEvent);
            transactionManager.commit(transaction);
            return commandResult;
        } catch (Exception ex) {
            if (transaction != null) {
                transactionManager.rollback(transaction);
            }
            throw BasicExceptionConverter.convert(ex, throwable -> new InfrastructureException(ex));
        }
    }

    protected AggregateBase getAggregate(AggregateCommand<?> command, AggregateModel model, Transaction transaction) {
        if (command.getAddress().getMethod().equals(AggregateAddress.CREATE_METHOD)) {
            try {
                return model.getAggregateClass().getConstructor().newInstance();
            } catch (Exception ex) {
                throw new InfrastructureException(ex);
            }
        } else {
            return aggregateRepository.read(model, command.getAddress().getAggregateId(), transaction)
                    .orElseThrow(() -> new CommandHandlerNotFoundException(command.getAddress()));
        }
    }
}
