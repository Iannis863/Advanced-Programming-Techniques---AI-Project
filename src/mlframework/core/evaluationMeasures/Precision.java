package mlframework.core.evaluationMeasures;

import mlframework.core.*;
import java.util.List;

public class Precision implements EvaluationMeasure<Double, Integer> {
    @Override
    public double evaluate(List<Instance<Double, Integer>> instances, List<Integer> predictions) {
        int truePositive = 0, falsePositive = 0;
        for (int i = 0; i < instances.size(); i++) {
            if (predictions.get(i) == 1 && instances.get(i).getLabel() == 1) truePositive++;
            if (predictions.get(i) == 1 && instances.get(i).getLabel() == 0) falsePositive++;
        }
        return (truePositive + falsePositive == 0) ? 0 : (double) truePositive / (truePositive + falsePositive);
    }
}