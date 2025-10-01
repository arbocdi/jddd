package ru.foodband.jddd.core.exception;

public class BusinessException extends DddException{

    public BusinessException(String message, String code) {
        super(message, code, ErrorCategory.BUSINESS);
    }

    public BusinessException(String message, String code, Throwable cause) {
        super(message, code, ErrorCategory.BUSINESS, cause);
    }
}
