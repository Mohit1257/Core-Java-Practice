package com.basics;

import java.util.Scanner;

public class CalculateSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side: ");
        double side = sc.nextDouble();

        double area = side * side;

        System.out.println("Area of square = " + area);
    }
}