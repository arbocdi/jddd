package ru.foodband.jddd.core.model.aggregate;

import lombok.AllArgsConstructor;
import lombok.Data;
import ru.foodband.jddd.core.exception.InfrastructureException;

import java.util.HashMap;
import java.util.Map;

public class AggregateModels {
    private final Map<ModelKey, AggregateModel> models = new HashMap<>();

    public void addModel(AggregateModel model) {
        ModelKey modelKey = new ModelKey(model);
        if (models.put(modelKey, model) != null) {
            throw new InfrastructureException("Duplicate models " + modelKey, "model.duplicate");
        }
    }

    public AggregateModel getModel(String context, String subject) {
        return models.get(new ModelKey(context, subject));
    }

    @Data
    @AllArgsConstructor
    private static class ModelKey {
        private final String context;
        private final String subject;

        public ModelKey(AggregateModel model) {
            context = model.getContext();
            subject = model.getSubject();
        }
    }
}
