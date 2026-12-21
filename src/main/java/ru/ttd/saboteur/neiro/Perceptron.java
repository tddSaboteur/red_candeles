package ru.ttd.saboteur.neiro;

import ru.ttd.saboteur.neiro.activation.ActivationFunction;
import ru.ttd.saboteur.neiro.error.BackwardError;

public class Perceptron {
    private double[] weight;
    private static final double bias = 1;
    private Double z;
    private double[] lastInputs;
    private final WeightGenerator weightGenerator;
    private final ActivationFunction activationFunction;

    public Perceptron(WeightGenerator weightGenerator, ActivationFunction activationFunction) {
        this.weightGenerator = weightGenerator;
        this.activationFunction = activationFunction;
    }

    public void initWeights(int countSignals) {
        weight = new double[countSignals + 1];
        initWeight();
    }

    private void initWeight() {
        for (int i = 0; i < weight.length; i++) {
            weight[i] = weightGenerator.getRandomValue();
        }
    }

    public double[] getWeights() {
        return weight;
    }

    public double calculate(double[] signals) {
        lastInputs = signals;
        double summ = calculateSignals(signals);
        return activationFunction.activate(summ);
    }

    private double calculateSignals(double[] signals) {
        double summ = 0.0;
        summ += bias * weight[0];
        for (int i = 0; i < signals.length; i++) {
            summ += signals[i] * weight[i + 1];
        }
        z = summ;
        return summ;
    }

    public void updateWeights(double error, double learningRate) {
        double deltaWeight = error * learningRate * activationFunction.derivative(z);
        weight[0] += deltaWeight * bias;

        for (int i = 0; i < lastInputs.length; i++) {
            weight[i+1] += deltaWeight * lastInputs[i];
        }
    }

    public double[] backward(double deltaError) throws BackwardError {
        if (z == null){
            throw new BackwardError("Обратный проход возможен только после прямого!");
        }
        double delta = deltaError * activationFunction.derivative(z);

        double[] result = new double[weight.length-1];
        //todo отступаем от bias
        for (int i = 1; i < weight.length; i++) {
            result[i-1] = weight[i] * delta;
        }

        return result;
    }
}
