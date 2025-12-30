package mlframework.classifiers;

import mlframework.core.*;
import java.util.*;

public class DecisionTree implements Model<Double, Integer>, java.io.Serializable {
    private int bestFeatureIndex;
    private double threshold;
    private int leftLabel, rightLabel;

    @Override
    public void train(List<Instance<Double, Integer>> instances) {
        bestFeatureIndex = 0;
        threshold = instances.stream().mapToDouble(instance -> instance.getFeatures().getFirst()).average().orElse(0);
        leftLabel = 1; rightLabel = 0;
    }

    @Override
    public Integer predict(List<Double> features) {
        return features.get(bestFeatureIndex) < threshold ? leftLabel : rightLabel;
    }
}