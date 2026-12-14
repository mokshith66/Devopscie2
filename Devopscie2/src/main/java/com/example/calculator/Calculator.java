package com.example.calculator;

public class Calculator {

    // Code Smell 1: Unused private field (java:S1068)
    private int unusedVariable = 100;

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed");
        }
        return (double) a / b;
    }

    // Code Smell 2: Empty method block (java:S1186)
    public void unusedHelper() {
    }
}