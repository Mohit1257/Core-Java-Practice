package com.loops;

public class PrintPrimeFactors {

    public static void main(String[] args) {
        int number = 84;
        int temp = number;
        int divisor = 2;
        System.out.println("Prime factors of " + number + ":");
        while (temp > 1) {
            if (temp % divisor == 0) {
                System.out.print(divisor + " ");
                temp = temp / divisor;
            } else {
                divisor++;
            }
        }
        System.out.println();
    }
}
