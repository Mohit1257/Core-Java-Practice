package com.ifelse;

public class CheckValidTriangle {
    public static void main(String[] args) {
        int a = 5;
        int b = 6;
        int c = 7;

        if (a > 0 && b > 0 && c > 0) {
            if (a + b > c && a + c > b && b + c > a) {
                System.out.println("Valid Triangle");
            } else {
                System.out.println("Invalid Triangle");
            }
        } else {
            System.out.println("Sides Must Be Positive");
        }
    }
}