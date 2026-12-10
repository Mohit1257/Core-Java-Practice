package com.loops;

public class CountdownUsingWhile {

    public static void main(String[] args) {
        int count = 10;
        while (count >= 1) {
            System.out.print(count + " ");
            count--;
        }
        System.out.println();
        System.out.println("Liftoff!");
    }
}
