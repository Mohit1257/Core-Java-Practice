package com.ifelse;

public class SimpleATMMenu {
    public static void main(String[] args) {
        double balance = 10000;
        double amount = 2000;
        int choice = 3;

        switch (choice) {
            case 1:
                System.out.println("Balance = " + balance);
                break;

            case 2:
                balance = balance + amount;
                System.out.println("Deposited = " + amount);
                System.out.println("Balance = " + balance);
                break;

            case 3:
                if (amount > 0 && amount <= balance) {
                    balance = balance - amount;
                    System.out.println("Withdrawn = " + amount);
                    System.out.println("Remaining Balance = " + balance);
                } else {
                    System.out.println("Insufficient Balance or Invalid Amount");
                }
                break;

            case 4:
                System.out.println("Thank You");
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}