package com.number;

public class CheckAutomorphicNumber {

    public static void main(String[] args) {
        int number = 76;
        long square = (long) number * number;
        long divisor = 1;
        int temp = number;

        if (number < 0) {
            System.out.println(number + " is not an Automorphic Number.");
        } else {
            while (temp > 0) {
                divisor = divisor * 10;
                temp = temp / 10;
            }

            if (square % divisor == number) {
                System.out.println(number + " is an Automorphic Number.");
            } else {
                System.out.println(number + " is not an Automorphic Number.");
            }
        }
    }
}
