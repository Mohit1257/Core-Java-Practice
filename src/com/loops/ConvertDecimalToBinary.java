package com.loops;

public class ConvertDecimalToBinary {

    public static void main(String[] args) {
        int number = 25;
        int temp = number;
        int binary = 0;
        int place = 1;
        while (temp > 0) {
            binary = binary + (temp % 2) * place;
            place = place * 10;
            temp = temp / 2;
        }
        System.out.println("Binary of " + number + " = " + binary);
    }
}
