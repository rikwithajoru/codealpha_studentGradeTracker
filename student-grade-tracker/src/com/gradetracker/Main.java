package com.gradetracker;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        DatabaseUtil.createTableIfNotExists();
        StudentService service = new StudentService();
        SwingUtilities.invokeLater(() -> new MainFrame(service));
    }
}
