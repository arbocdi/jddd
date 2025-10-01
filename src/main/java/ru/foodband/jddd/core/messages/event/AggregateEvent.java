package ru.foodband.jddd.core.messages.event;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.foodband.jddd.core.messages.address.AggregateAddress;
import ru.foodband.jddd.core.messages.command.AggregateCommand;

@Getter
@Setter
@ToString(callSuper = true)
public class AggregateEvent<T> extends Event<T> {
    private AggregateAddress address;
    private long aggregateVersion;

    protected AggregateEvent() {
    }

    public AggregateEvent(AggregateCommand<?> command, long aggregateVersion) {
        super(command.getId());
        this.address = command.getAddress();
        this.aggregateVersion = aggregateVersion;

    }
}
