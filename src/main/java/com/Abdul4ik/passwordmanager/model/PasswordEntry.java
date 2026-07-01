package com.Abdul4ik.passwordmanager.model;
import java.util.UUID;

public class PasswordEntry {
    private String id;
    private String service;
    private String login;
    private String password;
    private long createdAt;

    public PasswordEntry(String service, String login, String password) {
        this.id = UUID.randomUUID().toString();
        this.service = service;
        this.login = login;
        this.password = password;
        this.createdAt = System.currentTimeMillis();
    }

    public PasswordEntry() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getService() { return service; }
    public void setService(String service) { this.service = service; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "PasswordEntry{" +
                "service='" + service + '\'' +
                ", login='" + login + '\'' +
                '}';
    }
}