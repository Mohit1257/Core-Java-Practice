package com.loops;

public class FindLargestDigit {

    public static void main(String[] args) {
        int number = 48297;
        int temp = number;
        int largest = 0;
        if (temp < 0) {
            temp = -temp;
        }
        while (temp != 0) {
            int digit = temp % 10;
            if (digit > largest) {
                largest = digit;
            }
            temp = temp / 10;
        }
        System.out.println("Largest digit in " + number + " = " + largest);
    }
}
