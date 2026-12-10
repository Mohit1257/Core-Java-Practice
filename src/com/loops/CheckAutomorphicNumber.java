package com.loops;

public class CheckAutomorphicNumber {

    public static void main(String[] args) {
        int number = 25;
        int square = number * number;
        int temp = number;
        boolean isAutomorphic = true;
        if (number < 0) {
            isAutomorphic = false;
        }
        while (temp > 0) {
            if (temp % 10 != square % 10) {
                isAutomorphic = false;
                break;
            }
            temp = temp / 10;
            square = square / 10;
        }
        if (isAutomorphic) {
            System.out.println(number + " is an automorphic number");
        } else {
            System.out.println(number + " is not an automorphic number");
        }
    }
}
