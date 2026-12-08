package com.basics;

import java.util.Scanner;

public class CalculateEmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter basic salary: ");
        double basicSalary = sc.nextDouble();

        System.out.print("Enter HRA percentage: ");
        double hraPercentage = sc.nextDouble();

        System.out.print("Enter DA percentage: ");
        double daPercentage = sc.nextDouble();

        double hra = basicSalary * hraPercentage / 100;
        double da = basicSalary * daPercentage / 100;

        double grossSalary = basicSalary + hra + da;

        System.out.println("HRA = " + hra);
        System.out.println("DA = " + da);
        System.out.println("Gross Salary = " + grossSalary);
    }
}