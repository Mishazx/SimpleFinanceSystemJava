package ru.mishazx.financesystem;

import ru.mishazx.financesystem.utils.CustomIO;

import java.util.Scanner;
import java.util.UUID;

public class Main {


    private static UUID user_id;

    public UUID getUser_id() {
        return user_id;
    }

    public static void setUser_id(UUID user_id) {

    }

    public static void RunProgram() {
//        UUID auth = user_id;
//        if (user_id) {
//
//        }
    }

    private static void initUser(UUID id) {
        setUser_id(id);
    }

    public static void main(String[] args) {
//        CustomIO.Print();

        AuthService.register();
        initUser(UUID.randomUUID());
    }
}