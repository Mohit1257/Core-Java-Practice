package com.loops;

public class ContinueStatementDemo {

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Skipping i = " + i);
                continue;
            }
            System.out.println("Value of i = " + i);
        }
        System.out.println("Loop ended");
    }
}
