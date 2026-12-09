package com.ifelse;

public class CalculatorUsingIfElse {
    public static void main(String[] args) {
        double a = 20;
        double b = 10;
        char operator = '+';

        if (operator == '+') {
            System.out.println("Result = " + (a + b));
        } else if (operator == '-') {
            System.out.println("Result = " + (a - b));
        } else if (operator == '*') {
            System.out.println("Result = " + (a * b));
        } else if (operator == '/') {
            if (b != 0) {
                System.out.println("Result = " + (a / b));
            } else {
                System.out.println("Division by Zero Not Allowed");
            }
        } else if (operator == '%') {
            if (b != 0) {
                System.out.println("Result = " + (a % b));
            } else {
                System.out.println("Division by Zero Not Allowed");
            }
        } else {
            System.out.println("Invalid Operator");
        }
    }
}