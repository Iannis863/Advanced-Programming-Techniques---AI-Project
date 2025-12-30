package mlframework.utils;

import java.util.List;

public class Statistics {
    public static int[] getConfusionMatrix(List<Integer> actual, List<Integer> predicted) {
        int truePositive = 0, trueNegative = 0, falsePositive = 0, falseNegative = 0;
        for (int i = 0; i < actual.size(); i++) {
            if (actual.get(i) == 1 && predicted.get(i) == 1) truePositive++;
            else if (actual.get(i) == 0 && predicted.get(i) == 0) trueNegative++;
            else if (actual.get(i) == 0 && predicted.get(i) == 1) falsePositive++;
            else falseNegative++;
        }
        return new int[]{truePositive, trueNegative, falsePositive, falseNegative};
    }
}