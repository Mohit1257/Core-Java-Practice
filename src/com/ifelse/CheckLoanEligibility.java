package com.ifelse;

public class CheckLoanEligibility {
    public static void main(String[] args) {
        int age = 30;
        double salary = 30000;

        if (age >= 21) {
            if (salary >= 25000) {
                System.out.println("Eligible for Loan");
            } else {
                System.out.println("Salary Criteria Not Met");
            }
        } else {
            System.out.println("Age Criteria Not Met");
        }
    }
}