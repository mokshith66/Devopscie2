package com.example.calculator;

/**
 * Provides basic arithmetic operations.
 */
public class Calculator {

    public int add(int first, int second) {
        return first + second;
    }

    public int subtract(int first, int second) {
        return first - second;
    }

    public int multiply(int first, int second) {
        return first * second;
    }

    public double divide(int first, int second) {
        if (second == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) first / second;
    }
    public void qualityIssuesDemo() {

        int unusedVariable = 100;

        if (true) {
            System.out.println("SonarQube issue demonstration");
        }

        String message = "Hello";
        message = "Hello";
    }
}

