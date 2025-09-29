package ru.mishazx.financesystem.handlers;

import ru.mishazx.financesystem.exceptions.InvalidLoginException;
import ru.mishazx.financesystem.exceptions.InvalidPasswordException;

import java.util.regex.Pattern;

public class ValidatorHandler {
    private static final String PASSWORD_PATTERN =
            "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
    private static final Pattern latinOnlyPattern = Pattern.compile("^[a-zA-Z0-9@#$%^&+=!]*$");
    private static final Pattern loginPattern = Pattern.compile("^[a-zA-Z0-9._-]{3,}$");
//    private static final Pattern loginPattern = Pattern.compile("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]){3,}$");
//    private static final Pattern loginPattern = Pattern.compile("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{3,}$");
//    private static final Pattern loginPattern = Pattern.compile("^[a-zA-Z]{3,}$");


    private static final Pattern passwordPattern = Pattern.compile(PASSWORD_PATTERN);

    public static String validLogin(String login) throws InvalidLoginException {
        if (!isLoginValid(login)) {
            throw new InvalidLoginException("Логин должен содержать только английские буквы и быть не короче 3 символов");
        }
        return login;
    }

    private static boolean isLoginValid(String login) {
        return loginPattern.matcher(login).matches();
    }

    public static String validPassword(String password) throws InvalidPasswordException {
        if (!isPasswordValid(password)) {
            throw new InvalidPasswordException("Пароль не удовлетворяет требованиям безопасности!");
        }
        return password;
    }

    private static boolean isPasswordValid(String password) throws InvalidPasswordException {
        StringBuilder errorMessage = new StringBuilder("Пароль не соответствует следующим требованиям:");

        if (password == null || password.isEmpty()) {
            errorMessage.append("\n- Пароль не может быть пустым");
        } else {
            if (password.length() < 8) {
                errorMessage.append("\n- Пароль должен быть длиннее 8 символов");
            }
            if (!password.matches(".*[0-9].*")) {
                errorMessage.append("\n- Пароль должен содержать хотя бы одну цифру");
            }
            if (!password.matches(".*[a-z].*")) {
                errorMessage.append("\n- Пароль должен содержать хотя бы одну английскую строчную букву");
            }
            if (!password.matches(".*[A-Z].*")) {
                errorMessage.append("\n- Пароль должен содержать хотя бы одну английскую заглавную букву");
            }
            if (!password.matches(".*[@#$%^&+=!].*")) {
                errorMessage.append("\n- Пароль должен содержать хотя бы один специальный символ из набора @#$%^&+=!");
            }
            if (password.contains(" ")) {
                errorMessage.append("\n- Пароль не должен содержать пробелы");
            }
            if (!latinOnlyPattern.matcher(password).matches()) {
                errorMessage.append("\n- Пароль должен содержать только латинские буквы, цифры и специальные символы");
            }
        }

        if (errorMessage.length() > 40) { // 40 - длина начального сообщения
            throw new InvalidPasswordException(errorMessage.toString());
        }

        return true; // Если все проверки пройдены, возвращаем true
    }


//    private static boolean isPasswordValid(String password) throws InvalidPasswordException {
//        if (password == null || password.isEmpty()) {
//            throw new InvalidPasswordException("Пароль не может быть пустым");
//        }
//        if (password.length() < 8) {
//            throw new InvalidPasswordException("Пароль должен быть длиннее 8 символов");
//        }
//        if (!password.matches(".*[0-9].*")) {
//            throw new InvalidPasswordException("Пароль должен содержать хотя бы одну цифру");
//        }
//        if (!password.matches(".*[a-z].*")) {
//            throw new InvalidPasswordException("Пароль должен содержать хотя бы одну английскую строчную букву");
//        }
//        if (!password.matches(".*[A-Z].*")) {
//            throw new InvalidPasswordException("Пароль должен содержать хотя бы одну английскую заглавную букву");
//        }
//        if (!password.matches(".*[@#$%^&+=!].*")) {
//            throw new InvalidPasswordException("Пароль должен содержать хотя бы один специальный символ из набора @#$%^&+=!");
//        }
//        if (password.contains(" ")) {
//            throw new InvalidPasswordException("Пароль не должен содержать пробелы");
//        }
//        if (!latinOnlyPattern.matcher(password).matches()) {
//            throw new InvalidPasswordException("Пароль должен содержать только латинские буквы, цифры и специальные символы");
//        }
//        return passwordPattern.matcher(password).matches();
//    }
}
