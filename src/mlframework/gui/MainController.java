package mlframework.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import mlframework.core.*;
import mlframework.core.evaluationMeasures.*;
import mlframework.classifiers.*;
import mlframework.utils.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.*;

public class MainController {
    @FXML private Label fileNameLabel;
    @FXML private ComboBox<String> algorithmSelector;
    @FXML private TextField hyperparameterField;
    @FXML private Slider splitSlider;
    @FXML private TextArea resultsArea;
    @FXML private Label labelTruePositive, labelTrueNegative, labelFalsePositive, labelFalseNegative;

    private List<Instance<Double, Integer>> fullDataset;
    private Model<Double, Integer> trainedModel;

    @FXML
    public void initialize() {
        algorithmSelector.getItems().addAll("KNN", "Perceptron", "Naive Bayes", "Logistic Regression", "Decision Tree");
    }

    @FXML
    private void handleFileSelection() {
        FileChooser fileChooser = new FileChooser();
        File selectedFile = fileChooser.showOpenDialog(null);
        if (selectedFile != null) {
            fileNameLabel.setText(selectedFile.getName());
            try {
                fullDataset = DataLoader.loadCSV(selectedFile.getAbsolutePath());
            } catch (Exception e) {
                resultsArea.setText("Error loading file: " + e.getMessage());
            }
        }
    }

    @FXML
    private void handleRun() {
        if (fullDataset == null || algorithmSelector.getValue() == null) return;

        Collections.shuffle(fullDataset);
        int splitIndex = (int) (fullDataset.size() * (splitSlider.getValue() / 100.0));
        List<Instance<Double, Integer>> trainSet = fullDataset.subList(0, splitIndex);
        List<Instance<Double, Integer>> testSet = fullDataset.subList(splitIndex, fullDataset.size());

        Model<Double, Integer> model = getModel();
        model.train(trainSet);
        trainedModel = model;
        List<Integer> predictionSet = model.test(testSet);

        EvaluationMeasure<Double, Integer> accuracyCalculator = new Accuracy<>();
        double accuracy = accuracyCalculator.evaluate(testSet, predictionSet);

        EvaluationMeasure<Double, Integer> precisionCalculator = new Precision();
        double precision = precisionCalculator.evaluate(testSet, predictionSet);

        EvaluationMeasure<Double, Integer> recallCalculator = new Recall();
        double recall = recallCalculator.evaluate(testSet, predictionSet);

        EvaluationMeasure<Double, Integer> f1Calculator = (instances, predictions) -> {
            double precisionScore = precisionCalculator.evaluate(instances, predictions);
            double recallScore = recallCalculator.evaluate(instances, predictions);
            return (precisionScore + recallScore == 0) ? 0 : 2 * (precisionScore * recallScore) / (precisionScore + recallScore);
        };
        double f1Score = f1Calculator.evaluate(testSet, predictionSet);

        EvaluationMeasure<Double, Integer> matthewsCorrelationCalculator = new MatthewsCorrelation();
        double matthewsCorrelation = matthewsCorrelationCalculator.evaluate(testSet, predictionSet);

        int[] confusionMatrix = Statistics.getConfusionMatrix(
                testSet.stream().map(Instance::getLabel).toList(),
                predictionSet
        );
        labelTruePositive.setText(String.valueOf(confusionMatrix[0]));
        labelTrueNegative.setText(String.valueOf(confusionMatrix[1]));
        labelFalsePositive.setText(String.valueOf(confusionMatrix[2]));
        labelFalseNegative.setText(String.valueOf(confusionMatrix[3]));

        resultsArea.setText("--- Model Performance ---");
        resultsArea.appendText(String.format("\nAccuracy:  %.2f%%", accuracy * 100));
        resultsArea.appendText(String.format("\nPrecision: %.2f", precision));
        resultsArea.appendText(String.format("\nRecall:    %.2f", recall));
        resultsArea.appendText(String.format("\nF1 Score:  %.2f", f1Score));
        resultsArea.appendText(String.format("\nMatthews Correlation Coefficient:       %.2f", matthewsCorrelation));
    }

    private Model<Double, Integer> getModel() {
        Model<Double, Integer> model;
        if (algorithmSelector.getValue().equals("KNN")) {
            model = new KNNClassifier<>(Integer.parseInt(hyperparameterField.getText()));
        } else if (algorithmSelector.getValue().equals("Perceptron")) {
            model = new PerceptronClassifier(0.1, Integer.parseInt(hyperparameterField.getText()));
        } else if (algorithmSelector.getValue().equals("Naive Bayes")) {
            model = new NaiveBayesClassifier();
        }
        else if (algorithmSelector.getValue().equals("Logistic Regression")) {
            model = new LogisticRegression();
        }
        else{
            model = new DecisionTree();
        }
        return model;
    }

    @FXML
    private void handleSaveModel() {
        if (trainedModel == null) {
            resultsArea.setText("No trained model to save! Train one first.");
            return;
        }
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Trained Model");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Serialized Files", "*.ser"));
        File file = fileChooser.showSaveDialog(null);
        if (file != null) {
            try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(file))) {
                objectOutputStream.writeObject(trainedModel);
                resultsArea.appendText("\nModel successfully saved to: " + file.getName());
            } catch (IOException e) {
                resultsArea.setText("Error saving model: " + e.getMessage());
            }
        }
    }
}