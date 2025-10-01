package ru.foodband.jddd.jackson.serialize;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.databind.type.TypeFactory;
import ru.foodband.jddd.core.exception.InfrastructureException;
import ru.foodband.jddd.core.messages.Message;
import ru.foodband.jddd.core.serialize.MessageDeserializer;

public class JacksonMessageDeserializer implements MessageDeserializer {
    private final ObjectMapper om;

    public JacksonMessageDeserializer(ObjectMapper om) {
        this.om = Mappers.fieldOnlyMapper(om);
    }

    @Override
    public Message<?> deserialize(String string) {
        try {
            final JsonNode root = om.readTree(string);
            final String msgClassName = root.get("messageClass").asText();
            final String payloadClassName = root.get("payloadClass").asText();
            final JsonNode msgNode = root.get("message");

            Class<?> msgRaw = Class.forName(msgClassName);
            Class<?> payloadRaw = Class.forName(payloadClassName);

            // 1) Тип для payload
            TypeFactory tf = om.getTypeFactory();
            JavaType payloadType = tf.constructType(payloadRaw);

            // 2) Параметризованный тип Message<P>: например OrderCommand<CreateOrder>
            JavaType messageType = tf.constructParametricType(msgRaw, payloadType);

            // 3) Десериализация message c учетом типа P
            ObjectReader rdr = om.readerFor(messageType);
            return rdr.readValue(msgNode);
        } catch (Exception e) {
            throw new InfrastructureException(e);
        }
    }
}
