package com.Abdul4ik.passwordmanager.ui;

import com.Abdul4ik.passwordmanager.model.PasswordEntry;

import javax.swing.*;
import java.awt.*;

public class AddEntryDialog extends JDialog {
    private JTextField serviceField;
    private JTextField loginField;
    private JPasswordField passwordField;
    private boolean confirmed = false;

    public AddEntryDialog(Frame owner) {
        super(owner, "Добавить запись", true);
        setSize(520, 280);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        // --- Панель с полями ---
        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.anchor = GridBagConstraints.WEST;

        Dimension fieldSize = new Dimension(320, 28);

        // Метки и поля
        JLabel serviceLabel = new JLabel("Сервис (например, Google):");
        serviceField = new JTextField();
        serviceField.setPreferredSize(fieldSize);

        JLabel loginLabel = new JLabel("Логин (email или имя):");
        loginField = new JTextField();
        loginField.setPreferredSize(fieldSize);

        JLabel passwordLabel = new JLabel("Пароль:");
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(fieldSize);

        // Добавляем в панель
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        fieldsPanel.add(serviceLabel, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        fieldsPanel.add(serviceField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        fieldsPanel.add(loginLabel, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        fieldsPanel.add(loginField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        fieldsPanel.add(passwordLabel, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        fieldsPanel.add(passwordField, gbc);

        add(fieldsPanel, BorderLayout.CENTER);

        // --- Кнопки внизу ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton okButton = new JButton("Сохранить");
        JButton cancelButton = new JButton("Отмена");

        okButton.addActionListener(e -> {
            if (validateFields()) {
                confirmed = true;
                dispose();
            }
        });

        cancelButton.addActionListener(e -> {
            confirmed = false;
            dispose();
        });

        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    }

    // Проверка, что поля заполнены
    private boolean validateFields() {
        if (serviceField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Поле 'Сервис' обязательно для заполнения",
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (loginField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Поле 'Логин' обязательно для заполнения",
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (passwordField.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this,
                    "Поле 'Пароль' обязательно для заполнения",
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public PasswordEntry getEntry() {
        return new PasswordEntry(
                serviceField.getText().trim(),
                loginField.getText().trim(),
                new String(passwordField.getPassword())
        );
    }
}