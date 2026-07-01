package com.Abdul4ik.passwordmanager.ui;

import com.Abdul4ik.passwordmanager.model.PasswordEntry;
import com.Abdul4ik.passwordmanager.service.PasswordService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainFrame extends JFrame {
    private final PasswordService service;
    private JTable table;
    private DefaultTableModel tableModel;

    public MainFrame() {
        this.service = new PasswordService();
        setTitle("Менеджер паролей");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Центрируем окно

        // Устанавливаем красивую тему Nimbus
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }

        initUI();
        refreshTable();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // --- Верхняя панель с кнопками ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton addButton = new JButton("➕ Добавить");
        JButton deleteButton = new JButton("🗑️ Удалить");
        JButton copyButton = new JButton("📋 Копировать пароль");
        JButton refreshButton = new JButton("🔄 Обновить");

        addButton.addActionListener(e -> showAddDialog());
        deleteButton.addActionListener(e -> deleteSelected());
        copyButton.addActionListener(e -> copyPassword());
        refreshButton.addActionListener(e -> refreshTable());

        topPanel.add(addButton);
        topPanel.add(deleteButton);
        topPanel.add(copyButton);
        topPanel.add(refreshButton);

        add(topPanel, BorderLayout.NORTH);

        // --- Таблица ---
        String[] columns = {"Сервис", "Логин", "Пароль", "ID"};
        tableModel = new DefaultTableModel(columns, 0) {
            // Делаем ячейки с паролем нередактируемыми
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        // Скрываем колонку с ID (она нужна только для внутренней логики)
        table.getColumnModel().getColumn(3).setMinWidth(0);
        table.getColumnModel().getColumn(3).setMaxWidth(0);
        table.getColumnModel().getColumn(3).setPreferredWidth(0);

        // При двойном клике — копировать пароль
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    copyPassword();
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // --- Нижняя панель со статистикой ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        JLabel statusLabel = new JLabel("Всего записей: 0");
        bottomPanel.add(statusLabel);
        add(bottomPanel, BorderLayout.SOUTH);

        // Сохраняем статус для обновления
        bottomPanel.putClientProperty("statusLabel", statusLabel);
    }

    // Обновить таблицу
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (PasswordEntry entry : service.getAllEntries()) {
            // Пароль показываем звездочками
            String hiddenPassword = "••••••";
            tableModel.addRow(new Object[]{
                    entry.getService(),
                    entry.getLogin(),
                    hiddenPassword,
                    entry.getId()
            });
        }

        // Обновляем статус внизу
        JPanel bottomPanel = (JPanel) getContentPane().getComponent(2);
        JLabel statusLabel = (JLabel) bottomPanel.getClientProperty("statusLabel");
        if (statusLabel != null) {
            statusLabel.setText("Всего записей: " + service.getCount());
        }
    }

    // Показать диалог добавления
    private void showAddDialog() {
        AddEntryDialog dialog = new AddEntryDialog(this);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            PasswordEntry entry = dialog.getEntry();
            service.addEntry(entry);
            refreshTable();
            JOptionPane.showMessageDialog(this,
                    "Запись успешно добавлена!",
                    "Успех",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Удалить выбранную запись
    private void deleteSelected() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Выберите запись для удаления",
                    "Ошибка",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Вы уверены, что хотите удалить запись?",
                "Подтверждение",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String id = (String) tableModel.getValueAt(selectedRow, 3);
            service.deleteEntry(id);
            refreshTable();
        }
    }

    // Копировать пароль в буфер обмена
    private void copyPassword() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Выберите запись, чтобы скопировать пароль",
                    "Ошибка",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String id = (String) tableModel.getValueAt(selectedRow, 3);
        PasswordEntry entry = service.findById(id);
        if (entry != null) {
            StringSelection selection = new StringSelection(entry.getPassword());
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
            JOptionPane.showMessageDialog(this,
                    "Пароль скопирован в буфер обмена!",
                    "Успех",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Главный метод для запуска
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}