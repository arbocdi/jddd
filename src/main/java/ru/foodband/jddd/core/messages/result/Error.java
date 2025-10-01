package ru.foodband.jddd.core.messages.result;

import lombok.Data;
import ru.foodband.jddd.core.exception.*;

import java.util.HashMap;
import java.util.Map;

@Data
public class Error {
    private String errorMessage;
    private String errorClass;
    private String errorCode;
    private ErrorCategory category;
    private Map<String, String> details = new HashMap<>();

    protected Error() {
    }

    public Error(DddException e) {
        errorMessage = e.getMessage();
        errorClass = e.getClass().getName();
        errorCode = e.getCode();
        category = e.getCategory();
        details = e.getDetails();
    }

    public DddException toException() {
        return switch (category) {
            case CLIENT -> new ClientException(errorMessage, errorCode).addDetails(details);
            case BUSINESS -> new BusinessException(errorMessage, errorCode).addDetails(details);
            case INFRASTRUCTURE -> new InfrastructureException(errorMessage, errorCode).addDetails(details);
        };
    }
}
