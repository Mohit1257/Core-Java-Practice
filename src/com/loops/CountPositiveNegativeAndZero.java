package com.loops;

public class CountPositiveNegativeAndZero {

    public static void main(String[] args) {
        int positive = 0;
        int negative = 0;
        int zero = 0;
        for (int i = -5; i <= 5; i++) {
            if (i > 0) {
                positive++;
            } else if (i < 0) {
                negative++;
            } else {
                zero++;
            }
        }
        System.out.println("Numbers checked: -5 to 5");
        System.out.println("Positive numbers = " + positive);
        System.out.println("Negative numbers = " + negative);
        System.out.println("Zero count = " + zero);
    }
}
