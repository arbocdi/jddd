package ru.foodband.jddd.core.messages.command;

import lombok.*;
import ru.foodband.jddd.core.messages.Message;
import ru.foodband.jddd.core.messages.address.AggregateAddress;

@Getter
@Setter
@ToString(callSuper = true)
@AllArgsConstructor
public class AggregateCommand<T> extends Message<T> {
    private AggregateAddress address;
    private Long expectedVersion;

    protected AggregateCommand(){

    }
}
