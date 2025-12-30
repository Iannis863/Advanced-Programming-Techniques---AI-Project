package mlframework.utils;

import mlframework.core.Instance;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class DataLoader {
    public static List<Instance<Double, Integer>> loadCSV(String path) throws Exception {
        return Files.lines(Paths.get(path))
                .map(line -> {
                    String[] parts = line.split(",");
                    List<Double> features = new ArrayList<>();
                    for (int i = 0; i < parts.length - 1; i++) {
                        features.add(Double.parseDouble(parts[i]));
                    }
                    Integer label = Integer.parseInt(parts[parts.length - 1]);
                    return new Instance<>(features, label);
                })
                .collect(Collectors.toList());
    }
}