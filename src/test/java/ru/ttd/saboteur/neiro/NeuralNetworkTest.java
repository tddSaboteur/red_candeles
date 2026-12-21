package ru.ttd.saboteur.neiro;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.ttd.saboteur.neiro.error.BackwardError;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
public class NeuralNetworkTest {
    NeuralNetwork neuralNetwork = new NeuralNetwork();
    @Mock
    PerceptronLayer perceptronLayer;
    @Mock
    PerceptronLayer perceptronLayer2;
    double[] output1 = {4,5,6,7};
    double[] output = {32.546,65,0,1};

    @Test
    void forwardTest(){
        //perceptronLayer = new PerceptronLayer(10,new PerceptronFactory(30,new WeightGenerator(),new ReluActivationFunction()));
        //perceptronLayer2 = new PerceptronLayer(5,new PerceptronFactory(10,new WeightGenerator(),new SigmoidActivationFunctionImpl()));

        double[] input = new double[]{1,2,3,4,5};
        double[] output1 = {4,5,6,7};

        when(perceptronLayer.calculate(input)).thenReturn(output1);
        when(perceptronLayer2.calculate(output1)).thenReturn(output);

        neuralNetwork.addLayer(perceptronLayer);
        neuralNetwork.addLayer(perceptronLayer2);

        double[] result = neuralNetwork.forward(input);
        assertEquals(result,output);
    }
    @Test
    void backward() throws BackwardError {
        double[] actualArray = {1,2,4,67};

        double[] backwardActual = {10.2,454,6,5};

        double[] errorDelta = {-31.546, -63, 4, 66};

        when(perceptronLayer2.backward(errorDelta)).thenReturn(backwardActual);

        when(perceptronLayer.backward(backwardActual)).thenReturn(any());

        neuralNetwork.addLayer(perceptronLayer);
        neuralNetwork.addLayer(perceptronLayer2);

        neuralNetwork.backward(actualArray,output);

    }
}
