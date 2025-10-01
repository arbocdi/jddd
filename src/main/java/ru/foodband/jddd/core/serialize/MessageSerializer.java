package ru.foodband.jddd.core.serialize;

import ru.foodband.jddd.core.messages.Message;

public interface MessageSerializer {
    String serialize(Message<?> message);
}
