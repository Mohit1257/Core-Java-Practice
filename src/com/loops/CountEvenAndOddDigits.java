package com.loops;

public class CountEvenAndOddDigits {

    public static void main(String[] args) {
        int number = 1234567;
        int temp = number;
        int evenCount = 0;
        int oddCount = 0;
        if (temp < 0) {
            temp = -temp;
        }
        while (temp != 0) {
            int digit = temp % 10;
            if (digit % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
            temp = temp / 10;
        }
        System.out.println("Number = " + number);
        System.out.println("Even digits = " + evenCount);
        System.out.println("Odd digits = " + oddCount);
    }
}
