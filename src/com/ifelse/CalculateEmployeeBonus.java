package com.ifelse;

public class CalculateEmployeeBonus {
    public static void main(String[] args) {
        double salary = 30000;
        int experience = 5;
        double bonus;
        

        if (experience >= 10) {
            bonus = salary * 0.20;
        } else if (experience >= 5) {
            bonus = salary * 0.10;
        } else if (experience >= 2) {
            bonus = salary * 0.05;
        } else {
            bonus = 0;
        }

        System.out.println("Bonus = " + bonus);
        System.out.println("Total Salary = " + (salary + bonus));
    }
}