package ru.foodband.jddd.core.messages;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MessageEnvelope<P,M extends Message<P>> {
    private String messageClass;
    private String payloadClass;
    private M message;

    public MessageEnvelope(M message) {
        this.messageClass = message.getClass().getName();
        this.payloadClass = message.getPayload().getClass().getName();
        this.message = message;
    }
}
