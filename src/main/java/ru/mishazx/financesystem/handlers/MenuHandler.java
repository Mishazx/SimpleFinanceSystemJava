package ru.mishazx.financesystem.handlers;

import java.util.Scanner;

public class MenuHandler {
    private final static Scanner scanner = new Scanner(System.in);

    public void printWelcome() {
        System.out.println("=== Приложение для управления финансами ===");
    }

    public void printAuthMenu() {
        System.out.println("\nL. Login");
        System.out.println("R. Register");
        System.out.println("E. Exit");
        System.out.print("Choise action: ");
    }

    public String readChoice() {
        return scanner.nextLine();
    }

    public static String readInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

}
