/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrationandloginapp;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class RegistrationAndLoginApp {

    // Variables to store user details
    private static String name;
    private static String surname;
    private static String regUsername;
    private static String regPassword;
    private static String cellphoneNum;

    private static Scanner scanner = new Scanner(System.in);

    public static void register() {
        System.out.println("\n--- Registration ---");

        System.out.print("Please enter your name: ");
        name = scanner.nextLine();

        System.out.print("Please enter your surname: ");
        surname = scanner.nextLine();

        do {
            System.out.print("Please enter your username (must contain '_' and be < 5 chars): ");
            regUsername = scanner.nextLine();
        } while (!checkUsername(regUsername));

        do {
            System.out.print("Please enter your password: ");
            regPassword = scanner.nextLine();
        } while (!checkPassword(regPassword));

        do {
            System.out.print("Please enter your cellphone number (+27xxxxxxxxx): ");
            cellphoneNum = scanner.nextLine();
        } while (!checkCellNumber(cellphoneNum));

        System.out.println("\nRegistration successful!");
    }

    public static void login() {
        System.out.println("\n--- Login ---");

        System.out.print("Enter your username: ");
        String enteredUser = scanner.nextLine();

        System.out.print("Enter your password: ");
        String enteredPass = scanner.nextLine();

        if (enteredUser.equals(regUsername) && enteredPass.equals(regPassword)) {
            System.out.println("Login successful! Welcome " + name + " " + surname);
        } else {
            System.out.println("Login failed. Check your credentials.");
        }
    }

    public static boolean checkUsername(String username) {
        if (username.contains("_") && username.length() < 5) {
            System.out.println("Username successfully captured.");
            return true;
        } else {
            System.out.println("Username is not correctly formatted.");
            return false;
        }
    }

    public static boolean checkPassword(String password) {
        boolean hasMinLength = password.length() >= 8;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecialChar = password.matches(".*[!@#$%^&*()].*");

        if (hasMinLength && hasUppercase && hasDigit && hasSpecialChar) {
            System.out.println("Password successfully captured.");
            return true;
        } else {
            System.out.println("Password is not correctly formatted, please ensure that the password has eight characters, a capital letter, a number and a special character");
            return false;
        }
    }

    public static boolean checkCellNumber(String cellphone) {
        boolean hasCountryCode = cellphone.startsWith("+27");
        boolean hasDigits = cellphone.matches("\\+27\\d{9}");

        if (hasCountryCode && hasDigits) {
            System.out.println("Cell number successfully captured.");
            return true;
        } else {
            System.out.println("Cell number is not correctly formatted.");
            return false;
        }
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\nHi there, Welcome to our App");
            System.out.println("===============================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit App");
            System.out.print("Enter choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 3);
    }
}
