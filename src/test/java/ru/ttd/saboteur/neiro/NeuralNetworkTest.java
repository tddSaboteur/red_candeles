package ru.ttd.saboteur.neiro;

import org.junit.jupiter.api.Test;
import ru.ttd.saboteur.neiro.activation.PerceptronFactory;
import ru.ttd.saboteur.neiro.activation.ReluActivationFunction;
import ru.ttd.saboteur.neiro.activation.SigmoidActivationFunctionImpl;

public class NeuralNetworkTest {
    NeuralNetwork neuralNetwork = new NeuralNetwork();
    PerceptronLayer perceptronLayer;
    PerceptronLayer perceptronLayer2;
    @Test
    void init(){
        perceptronLayer = new PerceptronLayer(10,new PerceptronFactory(30,new WeightGenerator(),new ReluActivationFunction()));
        perceptronLayer2 = new PerceptronLayer(5,new PerceptronFactory(10,new WeightGenerator(),new SigmoidActivationFunctionImpl()));

        neuralNetwork.addLayer(perceptronLayer);
        neuralNetwork.addLayer(perceptronLayer2);
    }
}
