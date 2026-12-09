package com.ifelse;

public class LargestOfTwoUsingTernary {
    public static void main(String[] args) {
        int a = 50;
        int b = 30;

        int largest = (a > b) ? a : b;

        System.out.println("Largest = " + largest);
    }
}