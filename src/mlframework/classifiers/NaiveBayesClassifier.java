package mlframework.classifiers;

import mlframework.core.Instance;
import mlframework.core.Model;
import java.util.*;
import java.util.stream.Collectors;

public class NaiveBayesClassifier implements Model<Double, Integer>, java.io.Serializable {
    private final Map<Integer, Double[]> means = new HashMap<>();
    private final Map<Integer, Double[]> variances = new HashMap<>();
    private final Map<Integer, Double> priors = new HashMap<>();

    @Override
    public void train(List<Instance<Double, Integer>> instances) {
        Map<Integer, List<List<Double>>> grouped = instances.stream()
                .collect(Collectors.groupingBy(Instance::getLabel,
                        Collectors.mapping(Instance::getFeatures, Collectors.toList())));

        int numberOfFeatures = instances.getFirst().getFeatures().size();

        for (Integer label : grouped.keySet()) {
            List<List<Double>> classFeatures = grouped.get(label);
            priors.put(label, (double) classFeatures.size() / instances.size());
            Double[] means = new Double[numberOfFeatures];
            Double[] variances = new Double[numberOfFeatures];
            for (int i = 0; i < numberOfFeatures; i++) {
                final int index = i;
                double mean = classFeatures.stream().mapToDouble(doubles -> doubles.get(index)).average().orElse(0.0);
                double variance = classFeatures.stream().mapToDouble(doubles -> Math.pow(doubles.get(index) - mean, 2)).average().orElse(0.0001);
                means[i] = mean;
                variances[i] = variance;
            }
            this.means.put(label, means);
            this.variances.put(label, variances);
        }
    }

    @Override
    public Integer predict(List<Double> features) {
        return priors.keySet().stream()
                .max(Comparator.comparingDouble(label -> calculateLogProbability(label, features)))
                .get();
    }

    private double calculateLogProbability(Integer label, List<Double> features) {
        double logProbability = Math.log(priors.get(label));
        Double[] mean = means.get(label);
        Double[] variance = variances.get(label);
        for (int i = 0; i < features.size(); i++) {
            double exponent = Math.exp(-Math.pow(features.get(i) - mean[i], 2) / (2 * variance[i]));
            double probability = (1 / Math.sqrt(2 * Math.PI * variance[i])) * exponent;
            logProbability += Math.log(Math.max(probability, 1e-9));
        }
        return logProbability;
    }
}