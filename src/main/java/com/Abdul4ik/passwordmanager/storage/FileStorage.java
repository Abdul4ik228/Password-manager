package com.Abdul4ik.passwordmanager.storage;
import com.Abdul4ik.passwordmanager.model.PasswordEntry; // наш класс PasswordEntrty

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private static final String FILE_PATH = System.getProperty("user.home") + "/.passwordmanager/data.json";
    private final Gson gson;

    public FileStorage() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        File dir = new File(System.getProperty("user.home") + "/.passwordmanager");
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public void save(List<PasswordEntry> entries) throws IOException {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            gson.toJson(entries, writer);
        }
    }

    public List<PasswordEntry> load() throws IOException {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (FileReader reader = new FileReader(file)) {
            Type listType = new TypeToken<List<PasswordEntry>>(){}.getType();
            List<PasswordEntry> entries = gson.fromJson(reader, listType);
            return entries != null ? entries : new ArrayList<>();
        } catch (Exception e) {
            // Если файл поврежден — возвращаем пустой список
            return new ArrayList<>();
        }
    }

}