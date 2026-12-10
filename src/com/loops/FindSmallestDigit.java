package com.loops;

public class FindSmallestDigit {

    public static void main(String[] args) {
        int number = 48297;
        int temp = number;
        int smallest = 9;
        if (temp < 0) {
            temp = -temp;
        }
        while (temp != 0) {
            int digit = temp % 10;
            if (digit < smallest) {
                smallest = digit;
            }
            temp = temp / 10;
        }
        System.out.println("Smallest digit in " + number + " = " + smallest);
    }
}
