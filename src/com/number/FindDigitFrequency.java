package com.number;

public class FindDigitFrequency {

    public static void main(String[] args) {
        int number = 1223334;
        int searchDigit = 3;
        long temp = Math.abs((long) number);
        int frequency = 0;

        do {
            if (temp % 10 == searchDigit) {
                frequency++;
            }
            temp = temp / 10;
        } while (temp > 0);

        System.out.println("Digit " + searchDigit + " appears " + frequency + " time(s) in " + number);
    }
}
