package ru.mishazx.financesystem;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import ru.mishazx.financesystem.models.User;
import ru.mishazx.financesystem.utils.CustomIO;

import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class DataService {
    public static final String DATABASE_FILE = "main.json";
    private static final Type USER_MAP_TYPE = new TypeToken<Map<String, User>>(){}.getType();
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
//            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
            .create();

    private static boolean checkDataFile() {
        File db_file = new File(DATABASE_FILE);
        if (!db_file.exists()) {
            try {
                if (db_file.createNewFile()) {
                    try (Writer writer = new FileWriter(db_file)) {
                        GSON.toJson(new HashMap<String, User>(), USER_MAP_TYPE, writer);
                    }
                    System.out.println("[ИНФО] - Создан новый файл базы данных: " + DATABASE_FILE);
                    return true;
                }
                return false;
            } catch (IOException e) {
                System.err.println("[ОШИБКА] - Произошла ошибка при создании файла базы данных: " + e.getMessage());
                return false;
            }
        }
        return true;
    }

    public static void saveData(Map<String, User> users) {
        if (!checkDataFile()) {
            return;
        }

        try (Writer writer = new FileWriter(DATABASE_FILE)) {
            GSON.toJson(users, USER_MAP_TYPE, writer);
        } catch (IOException e) {
            CustomIO.PrintError("Ошибка при сохранении данных: " + e.getMessage());
        }
    }

    public static Map<String, User> loadData() {
        if (!checkDataFile()) {
            return null;
        }

        try (Reader reader = new FileReader(DATABASE_FILE)) {
            return GSON.fromJson(reader, USER_MAP_TYPE);
        } catch (IOException | JsonSyntaxException e) {
            CustomIO.PrintError("Ошибка при загрузке данных: " + e.getMessage());
            return null;
        }
    }
}
