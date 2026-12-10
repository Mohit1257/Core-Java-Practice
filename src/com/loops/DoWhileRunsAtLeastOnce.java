package com.loops;

public class DoWhileRunsAtLeastOnce {

    public static void main(String[] args) {
        int number = 10;
        do {
            System.out.println("This statement runs once even though the condition is false, number = " + number);
            number++;
        } while (number < 5);
        System.out.println("Final value of number = " + number);
    }
}
