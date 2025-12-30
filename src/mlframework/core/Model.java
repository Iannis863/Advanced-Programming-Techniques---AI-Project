package mlframework.core;

import java.util.List;
import java.util.stream.Collectors;

public interface Model<F, L> {
    void train(List<Instance<F, L>> instances);

    default List<L> test(List<Instance<F, L>> instances) {
        return instances.stream()
                .map(instance -> predict(instance.getFeatures()))
                .collect(Collectors.toList());
    }

    L predict(List<F> features);
}