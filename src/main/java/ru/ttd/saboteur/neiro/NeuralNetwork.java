package ru.ttd.saboteur.neiro;

import ru.ttd.saboteur.neiro.error.BackwardError;

import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork {

    List<PerceptronLayer> perceptronLayers = new ArrayList<>();
    public void addLayer(PerceptronLayer perceptronLayer) {
        perceptronLayers.add(perceptronLayer);
    }

    public double[] forward(double[] input) {
        double[] result = input;
        for (PerceptronLayer layer: perceptronLayers){
            result = layer.calculate(result);
        }
        return result;
    }

    public void backward(double[] actual, double[] output) throws BackwardError {

        double[] errorDelta = calculateErrorDelta(actual,output);


        for (int i = perceptronLayers.size()-1; i>=0; i--){
            errorDelta = perceptronLayers.get(i).backward(errorDelta);
        }
    }
    private double[] calculateErrorDelta(double[] actual, double[] output){
        double[] errorDelta = new double[actual.length];

        for (int i = 0; i < actual.length; i++) {
            errorDelta[i] = actual[i] - output[i];
        }
        return errorDelta;
    }
}
