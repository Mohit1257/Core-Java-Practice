package com.ifelse;

public class CheckLoginCredentials {
    public static void main(String[] args) {
        String username = "mohit";
        String password = "java123";

        if (username.equals("mohit")) {
            if (password.equals("java123")) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Incorrect Password");
            }
        } else {
            System.out.println("Incorrect Username");
        }
    }
}