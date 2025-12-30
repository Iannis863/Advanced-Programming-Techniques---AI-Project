package mlframework.core.evaluationMeasures;

import mlframework.core.*;
import java.util.List;

public class Recall implements EvaluationMeasure<Double, Integer> {
    @Override
    public double evaluate(List<Instance<Double, Integer>> instances, List<Integer> predictions) {
        int truePositive = 0, falseNegative = 0;
        for (int i = 0; i < instances.size(); i++) {
            if (instances.get(i).getLabel() == 1 && predictions.get(i) == 1) truePositive++;
            if (instances.get(i).getLabel() == 1 && predictions.get(i) == 0) falseNegative++;
        }
        return (truePositive + falseNegative == 0) ? 0 : (double) truePositive / (truePositive + falseNegative);
    }
}