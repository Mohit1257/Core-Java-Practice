package com.ifelse;

public class LargestOfThreeNumbers {
    public static void main(String[] args) {
        int a = 50;
        int b = 80;
        int c = 30;

        if (a >= b) {
            if (a >= c) {
                System.out.println("Largest = " + a);
            } else {
                System.out.println("Largest = " + c);
            }
        } else {
            if (b >= c) {
                System.out.println("Largest = " + b);
            } else {
                System.out.println("Largest = " + c);
            }
        }
    }
}