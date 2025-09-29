package ru.mishazx.financesystem;

import ru.mishazx.financesystem.exceptions.InvalidLoginException;
import ru.mishazx.financesystem.exceptions.InvalidPasswordException;
import ru.mishazx.financesystem.handlers.MenuHandler;
import ru.mishazx.financesystem.handlers.ValidatorHandler;

import java.util.Scanner;
import java.util.UUID;

//import static ru.mishazx.financesystem.handlers;

public class AuthService {
    private static final Scanner scanner = new Scanner(System.in);
    private static UUID user_id;

    public static void register() {
        try {
            String login = ValidatorHandler.validLogin(
                    MenuHandler.readInput("Придумайте логин: "));

            String password = ValidatorHandler.validPassword(
                    MenuHandler.readInput("Придумайте пароль: "));

//            if (userService.register(login, password)) {
//                System.out.println("✅ Регистрация успешна!");
//            } else {
//                System.out.println("❌ Пользователь с таким логином уже существует!");
//            }
        } catch (IllegalArgumentException | InvalidPasswordException e) {
            System.out.println(e.getMessage());
        } catch (InvalidLoginException e) {
            throw new RuntimeException(e);
        }

    }


    public static void login() {
        String login = scanner.next("Введите логин");

        String password = scanner.next("Введите пароль");
    }
}
