package com.number;

public class FindSmallestDigit {

    public static void main(String[] args) {
        int number = 482915;
        long temp = Math.abs((long) number);
        int smallest = 9;

        if (temp == 0) {
            smallest = 0;
        }

        while (temp > 0) {
            int digit = (int) (temp % 10);
            if (digit < smallest) {
                smallest = digit;
            }
            temp = temp / 10;
        }

        System.out.println("Smallest digit in " + number + " is: " + smallest);
    }
}
