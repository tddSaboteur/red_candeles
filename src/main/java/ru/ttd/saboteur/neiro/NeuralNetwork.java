package ru.ttd.saboteur.neiro;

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

    public void backward(double[] actual,double[] output) {
        double[] previousActual = actual;
        for (int i = perceptronLayers.size()-1; i>=0; i--){
            previousActual = perceptronLayers.get(i).bacward(previousActual,output);
        }
    }
}
