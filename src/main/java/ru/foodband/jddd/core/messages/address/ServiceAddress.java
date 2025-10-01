package ru.foodband.jddd.core.messages.address;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ServiceAddress {
    private String context;
    private String subject;
    private String method;

    protected ServiceAddress(){

    }
}
