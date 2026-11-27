package ru.ttd.saboteur.neiro;

import ru.ttd.saboteur.neiro.activation.PerceptronFactory;
import ru.ttd.saboteur.neiro.extention.UpdateWeightsException;

public class PerceptronLayer {
    private final int countPerceptron;
    private final PerceptronFactory perceptronFactory;
    private double[] lastDataSet;
    private double[] laseResult;
    private Perceptron[] perceptrons;

    public PerceptronLayer(int countPerceptron, PerceptronFactory perceptronFactory) {
        this.countPerceptron = countPerceptron;
        this.perceptronFactory = perceptronFactory;
    }

    public double[] calculate(double[] dataSet) {
        initPerceptronArray();

        double[] result = new double[perceptrons.length];

        for (int i = 0; i < result.length; i++) {
            result[i] = perceptrons[i].calculate(dataSet);
        }
        laseResult = result;
        lastDataSet = dataSet;
        return result;
    }

    public void updateWeights(double[] actual, double learningRate) throws UpdateWeightsException {
        if (lastDataSet == null){
            throw new UpdateWeightsException("Мевозможно обновить веса нейросети, вычисления не производились!");
        }
        initPerceptronArray();
        double[] error = calculateErrors(actual);
        for (int i = 0; i < perceptrons.length; i++) {
            perceptrons[i].updateWeights(lastDataSet, error[i], learningRate);
        }
    }

    private void initPerceptronArray() {
        if(perceptrons == null) {
            perceptrons = new Perceptron[countPerceptron];
            for (int i = 0; i < countPerceptron; i++) {
                perceptrons[i] = perceptronFactory.createPerceptron();
            }
        }
    }

    public double[] calculateErrors( double[] actual) {
        double[] result = new double[actual.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = actual[i] - laseResult[i];
        }
        return result;
    }
}
