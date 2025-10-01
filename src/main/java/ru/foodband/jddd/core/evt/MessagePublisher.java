package ru.foodband.jddd.core.evt;

import ru.foodband.jddd.core.messages.Message;

public interface MessagePublisher {
    void publish(Message<?> message);
}
