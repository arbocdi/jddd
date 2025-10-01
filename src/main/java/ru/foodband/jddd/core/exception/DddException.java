package ru.foodband.jddd.core.exception;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

public class DddException extends RuntimeException {
    @Getter
    private final Map<String, String> details = new HashMap<>();
    @Getter
    private final String code;
    @Getter
    private final ErrorCategory category;

    public DddException(String message, String code, ErrorCategory category) {
        super(message);
        this.code = code;
        this.category = category;
    }

    public DddException(String message, String code, ErrorCategory category, Throwable cause) {
        super(message, cause);
        this.category = category;
        this.code = code;
    }

    public DddException addDetails(Map<String,String> details){
        this.details.putAll(details);
        return this;
    }


}
