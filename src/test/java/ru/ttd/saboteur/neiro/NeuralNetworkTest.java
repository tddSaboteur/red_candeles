package ru.ttd.saboteur.neiro;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
public class NeuralNetworkTest {
    public static final double LEARNING_RATE = 3.0;
    NeuralNetwork neuralNetwork = new NeuralNetwork();
    @Mock
    PerceptronLayer perceptronLayer;
    @Mock
    PerceptronLayer perceptronLayer2;
    @Test
    void forwardTest(){
        //perceptronLayer = new PerceptronLayer(10,new PerceptronFactory(30,new WeightGenerator(),new ReluActivationFunction()));
        //perceptronLayer2 = new PerceptronLayer(5,new PerceptronFactory(10,new WeightGenerator(),new SigmoidActivationFunctionImpl()));

        double[] input = new double[]{1,2,3,4,5};
        double[] output1 = {4,5,6,7};
        double[] output = {32.546,65,0,1};
        when(perceptronLayer.calculate(input)).thenReturn(output1);
        when(perceptronLayer2.calculate(output1)).thenReturn(output);

        neuralNetwork.addLayer(perceptronLayer);
        neuralNetwork.addLayer(perceptronLayer2);

        double[] result = neuralNetwork.forward(input);
        assertEquals(result,output);
    }
    @Test
    void backwardTest(){
        double[] actual = {2,45,6,7};
        double[] error = {};
        neuralNetwork.addLayer(perceptronLayer);
        neuralNetwork.addLayer(perceptronLayer2);
        doNothing().when(perceptronLayer).updateWeights(error, LEARNING_RATE);
        doNothing().when(perceptronLayer2).updateWeights(error, LEARNING_RATE);
        neuralNetwork.backward(actual);
    }
}
