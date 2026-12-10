package com.loops;

public class BreakStatementDemo {

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 6) {
                System.out.println("Break statement executed at i = " + i);
                break;
            }
            System.out.println("Value of i = " + i);
        }
        System.out.println("Loop ended");
    }
}
