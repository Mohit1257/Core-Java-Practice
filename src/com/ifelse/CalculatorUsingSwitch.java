package com.ifelse;

public class CalculatorUsingSwitch {
    public static void main(String[] args) {
        double a = 20;
        double b = 10;
        char operator = '*';

        switch (operator) {
            case '+':
                System.out.println("Result = " + (a + b));
                break;

            case '-':
                System.out.println("Result = " + (a - b));
                break;

            case '*':
                System.out.println("Result = " + (a * b));
                break;

            case '/':
                if (b != 0) {
                    System.out.println("Result = " + (a / b));
                } else {
                    System.out.println("Division by Zero Not Allowed");
                }
                break;

            case '%':
                if (b != 0) {
                    System.out.println("Result = " + (a % b));
                } else {
                    System.out.println("Division by Zero Not Allowed");
                }
                break;

            default:
                System.out.println("Invalid Operator");
        }
    }
}