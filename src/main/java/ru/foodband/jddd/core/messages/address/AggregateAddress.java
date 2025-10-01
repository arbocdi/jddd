package ru.foodband.jddd.core.messages.address;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AggregateAddress {
    public static final String CREATE_METHOD = "create";
    public static final String DELETE_METHOD = "DELETE";

    private String context;
    private String subject;
    private String method;
    private String aggregateId;

    protected AggregateAddress(){

    }
}
