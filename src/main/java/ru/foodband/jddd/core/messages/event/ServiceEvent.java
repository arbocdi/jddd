package ru.foodband.jddd.core.messages.event;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.foodband.jddd.core.messages.address.ServiceAddress;
import ru.foodband.jddd.core.messages.command.ServiceCommand;

@Getter
@Setter
@ToString(callSuper = true)
public class ServiceEvent<T> extends Event<T> {
    private ServiceAddress address;

    protected ServiceEvent(){

    }

    public ServiceEvent(ServiceCommand<?> serviceCommand) {
        super(serviceCommand.getId());
        address = serviceCommand.getAddress();
    }
}
