package mlframework.core;

import java.io.Serializable;
import java.util.List;

public class Instance<F, L> implements Serializable {
    private final List<F> features;
    private final L label;

    public Instance(List<F> features, L label) {
        this.features = features;
        this.label = label;
    }

    public List<F> getFeatures() { return features; }
    public L getLabel() { return label; }
}