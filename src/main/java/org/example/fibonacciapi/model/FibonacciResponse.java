package org.example.fibonacciapi.model;

public class FibonacciResponse {

    private int input;
    private int result;

    public FibonacciResponse(int input, int result) {
        this.input = input;
        this.result = result;
    }

    public int getInput() {
        return input;
    }

    public int getResult() {
        return result;
    }
}
