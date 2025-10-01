package ru.foodband.jddd.core.exception;

public class ClientException extends DddException{
    public ClientException(String message, String code) {
        super(message, code, ErrorCategory.CLIENT);
    }

    public ClientException(String message, String code, Throwable cause) {
        super(message, code, ErrorCategory.CLIENT, cause);
    }
}
