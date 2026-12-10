package com.loops;

public class SumOfFractionSeries {

    public static void main(String[] args) {
        int terms = 5;
        double sum = 0;
        for (int i = 1; i <= terms; i++) {
            sum = sum + 1.0 / i;
        }
        System.out.println("Sum of series 1/1 + 1/2 + ... + 1/" + terms + " = " + sum);
    }
}
