package mlframework.classifiers;

import mlframework.core.Instance;
import mlframework.core.Model;
import java.util.*;
import java.util.stream.Collectors;

public class KNNClassifier<L> implements Model<Double, L>, java.io.Serializable {
    private final int k;
    private List<Instance<Double, L>> trainingData;

    public KNNClassifier(int k) {
        this.k = k;
    }

    @Override
    public void train(List<Instance<Double, L>> instances) {
        this.trainingData = new ArrayList<>(instances);
    }

    @Override
    public L predict(List<Double> features) {
        return trainingData.stream()
                .sorted(Comparator.comparingDouble(instance -> euclideanDistance(features, instance.getFeatures())))
                .limit(k)
                .collect(Collectors.groupingBy(Instance::getLabel, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    private double euclideanDistance(List<Double> toPredictFeatures, List<Double> trainingDataFeatures) {
        double sum = 0;
        for (int i = 0; i < toPredictFeatures.size(); i++) {
            sum += Math.pow(toPredictFeatures.get(i) - trainingDataFeatures.get(i), 2);
        }
        return Math.sqrt(sum);
    }
}