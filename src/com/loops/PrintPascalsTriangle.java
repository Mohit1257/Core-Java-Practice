package com.loops;

public class PrintPascalsTriangle {

    public static void main(String[] args) {
        int rows = 5;
        for (int i = 0; i < rows; i++) {
            for (int space = 1; space <= rows - i - 1; space++) {
                System.out.print(" ");
            }
            int coefficient = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(coefficient + " ");
                coefficient = coefficient * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }
}
