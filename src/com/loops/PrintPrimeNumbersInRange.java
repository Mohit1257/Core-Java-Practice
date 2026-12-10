package com.loops;

public class PrintPrimeNumbersInRange {

    public static void main(String[] args) {
        int start = 1;
        int end = 50;
        System.out.println("Prime numbers between " + start + " and " + end + ":");
        for (int number = start; number <= end; number++) {
            if (number < 2) {
                continue;
            }
            boolean isPrime = true;
            for (int i = 2; i * i <= number; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(number + " ");
            }
        }
        System.out.println();
    }
}
