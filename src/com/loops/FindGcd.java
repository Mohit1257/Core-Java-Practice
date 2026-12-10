package com.loops;

public class FindGcd {

    public static void main(String[] args) {
        int a = 48;
        int b = 18;
        int x = a;
        int y = b;
        while (y != 0) {
            int remainder = x % y;
            x = y;
            y = remainder;
        }
        System.out.println("GCD of " + a + " and " + b + " = " + x);
    }
}
