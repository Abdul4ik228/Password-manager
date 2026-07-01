package com.Abdul4ik.passwordmanager.service;

import com.Abdul4ik.passwordmanager.model.PasswordEntry;
import com.Abdul4ik.passwordmanager.storage.FileStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PasswordService {
    private List<PasswordEntry> entries;
    private final FileStorage storage;

    public PasswordService() {
        this.storage = new FileStorage();
        this.entries = new ArrayList<>();
        loadData(); // Автоматически загружаем данные при создании
    }

    // Загрузить данные из файла
    public void loadData() {
        try {
            entries = storage.load();
        } catch (IOException e) {
            entries = new ArrayList<>();
        }
    }

    // Сохранить данные в файл
    public void saveData() {
        try {
            storage.save(entries);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Добавить запись
    public void addEntry(PasswordEntry entry) {
        entries.add(entry);
        saveData(); // Автосохранение
    }

    // Удалить запись по ID
    public boolean deleteEntry(String id) {
        boolean removed = entries.removeIf(e -> e.getId().equals(id));
        if (removed) {
            saveData(); // Автосохранение
        }
        return removed;
    }

    // Получить все записи (возвращаем копию, чтобы нельзя было изменить извне)
    public List<PasswordEntry> getAllEntries() {
        return new ArrayList<>(entries);
    }

    // Найти запись по ID
    public PasswordEntry findById(String id) {
        return entries.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Получить количество записей
    public int getCount() {
        return entries.size();
    }
}