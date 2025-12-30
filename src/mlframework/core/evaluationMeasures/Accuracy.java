package mlframework.core.evaluationMeasures;

import mlframework.core.*;
import java.util.List;

public class Accuracy<F, L> implements EvaluationMeasure<F, L> {
    @Override
    public double evaluate(List<Instance<F, L>> instances, List<L> predictions) {
        long correct = 0;
        for (int i = 0; i < instances.size(); i++) {
            if (instances.get(i).getLabel().equals(predictions.get(i))) correct++;
        }
        return (double) correct / instances.size();
    }
}