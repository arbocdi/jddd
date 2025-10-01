package ru.foodband.jddd.core.messages.result;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.foodband.jddd.core.messages.Message;
import ru.foodband.jddd.core.messages.command.ServiceCommand;

@Getter
@Setter
@ToString(callSuper = true)
public class ServiceCommandResult<T> extends Message<T> {
    private String commandId;
    private Error error;

    protected ServiceCommandResult() {
    }

    public ServiceCommandResult(ServiceCommand<?> command) {
        commandId = command.getId();
    }

    public boolean isError() {
        return error != null;
    }
}
