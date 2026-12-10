package com.loops;

public class PrintLeapYearsInRange {

    public static void main(String[] args) {
        int startYear = 2000;
        int endYear = 2030;
        System.out.println("Leap years between " + startYear + " and " + endYear + ":");
        for (int year = startYear; year <= endYear; year++) {
            if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
                System.out.print(year + " ");
            }
        }
        System.out.println();
    }
}
