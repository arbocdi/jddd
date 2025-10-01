package ru.foodband.jddd.core.aggregateManager;

import ru.foodband.jddd.core.aggregate.AggregateBase;
import ru.foodband.jddd.core.cmd.RepeatedCommandManager;
import ru.foodband.jddd.core.evt.MessagePublisher;
import ru.foodband.jddd.core.commandHandling.CommandHandlerNotFoundException;
import ru.foodband.jddd.core.shutdown.ShuttingDownException;
import ru.foodband.jddd.core.lock.AggregateLocker;
import ru.foodband.jddd.core.lock.Lock;
import ru.foodband.jddd.core.model.aggregate.AggregateModel;
import ru.foodband.jddd.core.model.aggregate.provider.AggregateModelProvider;
import ru.foodband.jddd.core.shutdown.ShutdownHook;
import ru.foodband.jddd.core.util.AggregateInjector;
import ru.foodband.jddd.core.aggregateRepository.transactional.AggregateRepository;

import java.util.Optional;

public class AggregateManagerBase implements AggregateManager {

    private final AggregateInjector aggregateInjector;
    private final AggregateLocker aggregateLocker;
    private final AggregateRepository aggregateRepository;
    private final RepeatedCommandManager repeatedCommandManager;
    private final MessagePublisher eventPublisher;
    private final ShutdownHook shutdownHook;
    private final AggregateModelProvider aggregateModelProvider;
    private final AggregateCommandHandler aggregateCommandExecutor;

    public AggregateManagerBase(AggregateInjector aggregateInjector,
                                AggregateLocker aggregateLocker,
                                AggregateRepository aggregateRepository,
                                RepeatedCommandManager repeatedCommandManager,
                                MessagePublisher eventPublisher,
                                ShutdownHook shutdownHook, AggregateModelProvider aggregateModelProvider,
                                AggregateCommandHandler aggregateCommandExecutor) {
        this.aggregateInjector = aggregateInjector;
        this.aggregateLocker = aggregateLocker;
        this.aggregateRepository = aggregateRepository;
        this.repeatedCommandManager = repeatedCommandManager;
        this.eventPublisher = eventPublisher;
        this.shutdownHook = shutdownHook;
        this.aggregateModelProvider = aggregateModelProvider;
        this.aggregateCommandExecutor = aggregateCommandExecutor;
    }

    @Override
    public <T extends DomainEvent> T on(AggregateCommand command) {
        if (shutdownHook.isShuttingDown()) throw new ShuttingDownException();

        Optional<T> t = repeatedCommandManager.on(command);
        if (t.isPresent()) return t.get();


        AggregateModel model = aggregateModelProvider.get().getModel(command.getAggregateType());
        if (model == null) throw new CommandHandlerNotFoundException(command);

        Lock lock = lock(command, model);
        try {
            AggregateBase aggregate = getAggregate(command, model);
            aggregateInjector.inject(aggregate);
            T result = aggregateCommandExecutor.handle(command, model, aggregate);

            if (command.getType().equals(AggregateCommand.CREATE)) {
                aggregateRepository.create(model, aggregate);
            } else if (command.getType().equals(AggregateCommand.DELETE)) {
                aggregateRepository.delete(model, aggregate.getId());
            } else aggregateRepository.update(model, aggregate);

            eventPublisher.publish(result);
            return result;
        } finally {
            aggregateLocker.release(lock);
        }
    }

    protected Lock lock(AggregateCommand command, AggregateModel model) {
        if (command.getType().equals(AggregateCommand.CREATE)) {
            return aggregateLocker.lockForCreate(model, command.getAggregateId());
        } else {
            return aggregateLocker.lockForUpdate(model, command.getAggregateId());
        }
    }

    protected AggregateBase getAggregate(AggregateCommand command, AggregateModel model) {
        if (command.getType().equals(AggregateCommand.CREATE)) {
            return model.newInstance();
        } else {
            return aggregateRepository.read(model, command.getAggregateId());
        }
    }
}
