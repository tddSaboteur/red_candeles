package ru.ttd.saboteur.neiro;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.ttd.saboteur.neiro.activation.ActivationFunction;
import ru.ttd.saboteur.neiro.error.BackwardError;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PerceptronTest {
    public static final int COUNT_SIGNALS = 10;

    @Mock
    WeightGenerator weightGenerator;
    @Mock
    ActivationFunction activationFunction;

    Perceptron perceptron;

    public static Stream<Arguments> providedInputs() {
        return Stream.of(
                Arguments.of(new double[]{1, 1}, 3),
                Arguments.of(new double[]{2, 2}, 5)
        );
    }

    @BeforeEach
    void before() {
        perceptron = new Perceptron(weightGenerator, activationFunction);
    }

    @Test
    void createInputTest() {
        perceptron.initWeights(COUNT_SIGNALS);
        assertEquals(COUNT_SIGNALS + 1, perceptron.getWeights().length);
    }

    @ParameterizedTest
    @MethodSource("providedInputs")
    void calculateTest(double[] inputs, double expected) {
        when(weightGenerator.getRandomValue()).thenReturn(1.0);
        when(activationFunction.activate(expected)).thenReturn(1.0);
        perceptron.initWeights(2);

        assertEquals(1, perceptron.calculate(inputs));
        verify(activationFunction, times(1)).activate(anyDouble());
    }

    @Test
    void initWeightRandomValue() {
        when(weightGenerator.getRandomValue()).thenReturn(1.0);
        perceptron.initWeights(COUNT_SIGNALS);
        verify(weightGenerator, times(COUNT_SIGNALS+1)).getRandomValue();
    }

    @ParameterizedTest
    @CsvSource({
            "0.5, 0.5, 0.2 , 1.0, 1.0, -0.5, 0.1, 0.475, 0.475, 0.17500000000000002, 0.5",
            //тест разные входы и веса, отрицательная ошибка
            "0.3, 0.7, 0.1, 2.0, 4.0, -0.5, 0.1, 0.25, 0.60,   0.07500000000000001,  0.5",
            //нулевой learning rate веса не должны меняться
            "0.5, 0.5, 0.3, 1.0, 1.0, -0.5, 0.0, 0.5,  0.5,    0.3,    0.5",
            //нулевой вход конкретный вес не меняется
            "0.4, 0.6, 0.4, 0.0, 5.0, 0.4,  0.2, 0.4,  0.8,    0.44000000000000006,   0.5",
            //нулевая ошибка
            "0.2, 0.8, 0.5, 9.0, 2.5, 0.0,  0.1, 0.2,  0.8,    0.5,0.5"
    })
    void updateWeightsTest(double startWeight1,
                           double startWeight2,
                           double startBias,
                           double in1,
                           double in2,
                           double error,
                           double learningRate,
                           double expectedW1,
                           double expectedW2,
                           double expectedBias,
                           double deriv) {
        double[] inputs = {in1, in2};

        when(weightGenerator.getRandomValue()).thenReturn(startBias,startWeight1, startWeight2);
        when(activationFunction.derivative(anyDouble())).thenReturn(deriv);

        perceptron.initWeights(inputs.length);
        perceptron.calculate(inputs);
        perceptron.updateWeights( error, learningRate);

        double[] expectedWeights = {expectedBias,expectedW1, expectedW2};
        assertArrayEquals(expectedWeights, perceptron.getWeights());
    }
    @Test
    void backwardTest_whenIsNoForward_shouldReturnError(){
        assertThrows(BackwardError.class,()->perceptron.backward(0));
    }
    @Test
    void backwardTest_whenIsForward_derivativeShouldGetWeightSumZ() throws BackwardError {
        double actualWeightSum = 9.0;
        when(weightGenerator.getRandomValue()).thenReturn(1.0);
        when(activationFunction.activate(anyDouble())).thenReturn(1.0);
        when(activationFunction.derivative(actualWeightSum)).thenReturn(9.0);


        perceptron.initWeights(3);

        perceptron.calculate(new double[]{1,3,4});

        perceptron.backward(1);

        verify(activationFunction).derivative(eq(actualWeightSum));
    }

    @Test
    void backwardTest_outputArraySizeShouldEqualsSignalArraySize() throws BackwardError {
        int countSignal = 3;
        perceptron.initWeights(countSignal);
        perceptron.calculate(new double[]{1,1,1});
        double [] res = perceptron.backward(0);
        assertEquals(countSignal, res.length);
    }

    @Test
    void backwardTest_outputValueMustMachTargetValue() throws BackwardError {
        double[] imputs = {1,2,3};
        double[] actuals = {9,0,-18};

        when(weightGenerator.getRandomValue()).thenReturn(0.0) // bias
                .thenReturn(0.5)
                .thenReturn(0.0)
                .thenReturn(-1.0);

        when(activationFunction.derivative(-2.5)).thenReturn(9.0);


        perceptron.initWeights(3);

        perceptron.calculate(imputs);

        double[] result = perceptron.backward(2);
        assertArrayEquals(result,actuals);

    }
}
