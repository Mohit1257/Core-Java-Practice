package com.loops;

public class FindFactorsOfNumber {

    public static void main(String[] args) {
        int number = 36;
        System.out.println("Factors of " + number + ":");
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
