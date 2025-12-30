package mlframework.core.evaluationMeasures;

import mlframework.core.Instance;
import mlframework.utils.Statistics;
import java.util.List;

public class MatthewsCorrelation implements EvaluationMeasure<Double, Integer> {
    @Override
    public double evaluate(List<Instance<Double, Integer>> instances, List<Integer> predictions) {
        List<Integer> actualSet = instances.stream().map(Instance::getLabel).toList();
        int[] confusionMatrix = Statistics.getConfusionMatrix(actualSet, predictions);
        double truePositive = confusionMatrix[0], trueNegative = confusionMatrix[1], falsePositive = confusionMatrix[2], falseNegative = confusionMatrix[3];
        double numerator = (truePositive * trueNegative) - (falsePositive * falseNegative);
        double denominator = Math.sqrt((truePositive + falsePositive) * (truePositive + falseNegative) * (trueNegative + falsePositive) * (trueNegative + falseNegative));
        return (denominator == 0) ? 0 : numerator / denominator;
    }
}