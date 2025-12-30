package mlframework.classifiers;
import mlframework.core.*;
import java.util.*;

public class PerceptronClassifier implements Model<Double, Integer>, java.io.Serializable {
    private double[] weights;
    private final double learningRate;
    private final int epochs;

    public PerceptronClassifier(double learningRate, int epochs) {
        this.learningRate = learningRate;
        this.epochs = epochs;
    }

    @Override
    public void train(List<Instance<Double, Integer>> instances) {
        int n = instances.getFirst().getFeatures().size();
        weights = new double[n + 1];
        for (int epoch = 0; epoch < epochs; epoch++) {
            for (Instance<Double, Integer> instance : instances) {
                int prediction = predict(instance.getFeatures());
                int error = instance.getLabel() - prediction;
                if (error != 0) {
                    for (int i = 0; i < n; i++) {
                        weights[i] += learningRate * error * instance.getFeatures().get(i);
                    }
                    weights[n] += learningRate * error;
                }
            }
        }
    }

    @Override
    public Integer predict(List<Double> features) {
        double sum = weights[weights.length - 1];
        for (int i = 0; i < features.size(); i++) {
            sum += weights[i] * features.get(i);
        }
        return sum >= 0 ? 1 : 0;
    }
}