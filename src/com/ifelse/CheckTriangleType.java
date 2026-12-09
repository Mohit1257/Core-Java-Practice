package com.ifelse;

public class CheckTriangleType {
    public static void main(String[] args) {
        int a = 5;
        int b = 5;
        int c = 5;

        if (a > 0 && b > 0 && c > 0 && a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Equilateral Triangle");
            } else if (a == b || b == c || a == c) {
                System.out.println("Isosceles Triangle");
            } else {
                System.out.println("Scalene Triangle");
            }
        } else {
            System.out.println("Invalid Triangle");
        }
    }
}