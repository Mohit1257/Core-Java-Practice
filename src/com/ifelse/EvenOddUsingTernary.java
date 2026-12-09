package com.ifelse;

public class EvenOddUsingTernary {
    public static void main(String[] args) {
        int number = 15;

        String result = (number % 2 == 0) ? "Even" : "Odd";

        System.out.println(result);
    }
}