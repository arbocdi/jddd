package ru.foodband.jddd.core.exception;

public class InfrastructureException extends DddException{
    public InfrastructureException(String message, String code) {
        super(message, code, ErrorCategory.INFRASTRUCTURE);
    }

    public InfrastructureException(String message, String code, Throwable cause) {
        super(message, code, ErrorCategory.INFRASTRUCTURE, cause);
    }
    public InfrastructureException(Throwable cause) {
        super(cause.getMessage(), "infrastructure", ErrorCategory.INFRASTRUCTURE, cause);
    }
}
