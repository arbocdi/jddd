package ru.foodband.jddd.core.messages.result;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.foodband.jddd.core.messages.Message;
import ru.foodband.jddd.core.messages.command.AggregateCommand;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@ToString(callSuper = true)
public class AggregateCommandResult<T> extends Message<T> {
    private String commandId;
    private Error error;
    private Map<String, String> details = new HashMap<>();
    private Long aggregateVersion;

    protected AggregateCommandResult() {
    }

    public AggregateCommandResult(AggregateCommand<?> command) {
        commandId = command.getId();
    }

    public AggregateCommandResult(AggregateCommand<?> command, long aggregateVersion) {
        commandId = command.getId();
        this.aggregateVersion = aggregateVersion;
    }

    public boolean isError() {
        return error != null;
    }

    public void throwException() {
        if (isError()) throw error.toException();
    }
}
