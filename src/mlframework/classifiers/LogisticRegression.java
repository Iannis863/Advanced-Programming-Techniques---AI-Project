package mlframework.classifiers;

import mlframework.core.Instance;
import mlframework.core.Model;
import java.util.List;

public class LogisticRegression implements Model<Double, Integer>, java.io.Serializable {
    private double[] weights;

    @Override
    public void train(List<Instance<Double, Integer>> instances) {
        int n = instances.getFirst().getFeatures().size();
        weights = new double[n + 1];

        int iterations = 1000;
        for (int iteration = 0; iteration < iterations; iteration++) {
            for (Instance<Double, Integer> instance : instances) {
                double z = weights[n];
                for (int i = 0; i < n; i++) z += weights[i] * instance.getFeatures().get(i);

                double prediction = 1.0 / (1.0 + Math.exp(-z));
                double error = instance.getLabel() - prediction;

                double learningRate = 0.01;
                for (int i = 0; i < n; i++)
                    weights[i] += learningRate * error * instance.getFeatures().get(i);
                weights[n] += learningRate * error;
            }
        }
    }

    @Override
    public Integer predict(List<Double> features) {
        double z = weights[weights.length - 1];
        for (int i = 0; i < features.size(); i++) z += weights[i] * features.get(i);
        return (1.0 / (1.0 + Math.exp(-z))) >= 0.5 ? 1 : 0;
    }
}