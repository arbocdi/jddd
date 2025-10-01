package ru.foodband.jddd.core.messages.event;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import ru.foodband.jddd.core.messages.Message;

@Getter
@Setter
@ToString(callSuper = true)
public class Event<T> extends Message<T> {
    private String commandId;

    protected Event() {
    }

    public Event(String commandId) {
        this.commandId = commandId;
    }
}
