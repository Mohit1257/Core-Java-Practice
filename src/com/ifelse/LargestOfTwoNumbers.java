package com.ifelse;

public class LargestOfTwoNumbers {
    public static void main(String[] args) {
        int a = 50;
        int b = 30;

        if (a > b) {
            System.out.println("Largest = " + a);
        } else if (b > a) {
            System.out.println("Largest = " + b);
        } else {
            System.out.println("Both Numbers are Equal");
        }
    }
}