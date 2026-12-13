package com.number;

public class PrintPrimeNumbersInRange {

    public static void main(String[] args) {
        int start = 1;
        int end = 50;

        System.out.println("Prime numbers between " + start + " and " + end + ":");
        for (int number = start; number <= end; number++) {
            boolean isPrime = true;

            if (number < 2) {
                isPrime = false;
            } else {
                for (int i = 2; i * i <= number; i++) {
                    if (number % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime) {
                System.out.print(number + " ");
            }
        }
        System.out.println();
    }
}
