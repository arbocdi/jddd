package ru.foodband.jddd.core.serialize;

import ru.foodband.jddd.core.messages.Message;

public interface MessageDeserializer {
     @SuppressWarnings("rawtypes")
     Message deserialize(String string);
}
