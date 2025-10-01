package ru.foodband.jddd.jackson.serialize;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.foodband.jddd.core.exception.InfrastructureException;
import ru.foodband.jddd.core.messages.Message;
import ru.foodband.jddd.core.messages.MessageEnvelope;
import ru.foodband.jddd.core.serialize.MessageSerializer;

public class JacksonMessageSerializer implements MessageSerializer {

    private final ObjectMapper om;

    public JacksonMessageSerializer(ObjectMapper om) {
        this.om = Mappers.fieldOnlyMapper(om);;
    }

    @Override
    public String serialize(Message<?> message) {
        try {
            return om.writeValueAsString(new MessageEnvelope<>(message));
        } catch (JsonProcessingException e) {
            throw new InfrastructureException(e);
        }
    }
}
