package com.ifelse;

public class SmallestOfThreeNumbers {
    public static void main(String[] args) {
        int a = 50;
        int b = 20;
        int c = 30;

        if (a <= b) {
            if (a <= c) {
                System.out.println("Smallest = " + a);
            } else {
                System.out.println("Smallest = " + c);
            }
        } else {
            if (b <= c) {
                System.out.println("Smallest = " + b);
            } else {
                System.out.println("Smallest = " + c);
            }
        }
    }
}