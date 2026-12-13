package com.number;

public class FindLargestDigit {

    public static void main(String[] args) {
        int number = 482915;
        long temp = Math.abs((long) number);
        int largest = 0;

        while (temp > 0) {
            int digit = (int) (temp % 10);
            if (digit > largest) {
                largest = digit;
            }
            temp = temp / 10;
        }

        System.out.println("Largest digit in " + number + " is: " + largest);
    }
}
