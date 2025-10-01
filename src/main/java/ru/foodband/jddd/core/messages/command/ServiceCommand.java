package ru.foodband.jddd.core.messages.command;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.foodband.jddd.core.messages.address.ServiceAddress;
import ru.foodband.jddd.core.messages.Message;

@Getter
@Setter
@ToString(callSuper = true)
@AllArgsConstructor
public class ServiceCommand<T> extends Message<T> {
    private ServiceAddress address;

    protected ServiceCommand(){

    }
}
