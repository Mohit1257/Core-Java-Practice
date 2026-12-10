package com.loops;

public class BreakAndContinuePracticalExample {

    public static void main(String[] args) {
        System.out.println("Searching for the first odd multiple of 7 greater than 30");
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                continue;
            }
            if (i <= 30) {
                continue;
            }
            if (i % 7 == 0) {
                System.out.println("Found the number: " + i);
                break;
            }
        }
    }
}
