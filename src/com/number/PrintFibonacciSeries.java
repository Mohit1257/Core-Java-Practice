package com.number;

public class PrintFibonacciSeries {

    public static void main(String[] args) {
        int terms = 10;
        long first = 0;
        long second = 1;

        System.out.println("Fibonacci series of " + terms + " terms:");
        for (int i = 1; i <= terms; i++) {
            System.out.print(first + " ");
            long next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }
}
