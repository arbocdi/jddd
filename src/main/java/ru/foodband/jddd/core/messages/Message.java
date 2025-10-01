package ru.foodband.jddd.core.messages;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Data
public class Message<T> {
    private String id = UUID.randomUUID().toString();
    private Map<String, String> metadata = new HashMap<>();
    private long createdAt = System.currentTimeMillis();
    private T payload;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Message<?> message = (Message<?>) o;
        return Objects.equals(id, message.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

