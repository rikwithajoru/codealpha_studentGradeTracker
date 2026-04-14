package com.gradetracker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {
    private final StudentService service;
    private final DefaultTableModel tableModel;
    private final JTable table;

    public MainFrame(StudentService service) {
        this.service = service;
        setTitle("Student Grade Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        // Table
        tableModel = new DefaultTableModel(new String[]{"Name", "Grade", "Letter"}, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel();
        JButton addBtn = new JButton("Add Student");
        JButton delBtn = new JButton("Delete Student");
        JButton searchBtn = new JButton("Search");
        JButton reportBtn = new JButton("Show Report");
        JButton exitBtn = new JButton("Exit");

        addBtn.addActionListener(e -> handleAddStudent());
        delBtn.addActionListener(e -> handleDeleteStudent());
        searchBtn.addActionListener(e -> handleSearch());
        reportBtn.addActionListener(e -> handleShowReport());
        exitBtn.addActionListener(e -> System.exit(0));

        btnPanel.add(addBtn);
        btnPanel.add(delBtn);
        btnPanel.add(searchBtn);
        btnPanel.add(reportBtn);
        btnPanel.add(exitBtn);
        add(btnPanel, BorderLayout.SOUTH);

        refreshTable();
        setVisible(true);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Student s : service.getAllStudents()) {
            tableModel.addRow(new Object[]{
                s.getName(),
                String.format("%.2f", s.getGrade()),
                CalculationUtil.classifyGrade(s.getGrade())
            });
        }
    }

    private void handleAddStudent() {
        String name = JOptionPane.showInputDialog(this, "Enter student name:");
        if (name == null || name.trim().isEmpty()) return;
        String gradeStr = JOptionPane.showInputDialog(this, "Enter grade (0-100):");
        if (gradeStr == null) return;
        try {
            float grade = Float.parseFloat(gradeStr.trim());
            service.addStudent(new Student(name.trim(), grade));
            refreshTable();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid grade. Please enter a numeric value.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDeleteStudent() {
        String name = JOptionPane.showInputDialog(this, "Enter exact student name to delete:");
        if (name == null || name.trim().isEmpty()) return;
        boolean deleted = service.deleteByName(name.trim());
        if (deleted) {
            JOptionPane.showMessageDialog(this, "Student deleted successfully.");
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "No student found with that name.", "Not Found", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleSearch() {
        String query = JOptionPane.showInputDialog(this, "Enter search query:");
        if (query == null) return;
        List<Student> results = service.searchByName(query.trim());
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students found matching \"" + query + "\".");
        } else {
            StringBuilder sb = new StringBuilder("Search Results:\n\n");
            for (Student s : results) {
                sb.append(String.format("%-20s %.2f  (%s)%n", s.getName(), s.getGrade(), CalculationUtil.classifyGrade(s.getGrade())));
            }
            JOptionPane.showMessageDialog(this, sb.toString(), "Search Results", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleShowReport() {
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No student records available.", "Report", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        List<Float> grades = new ArrayList<>();
        for (Student s : students) grades.add(s.getGrade());
        String report = String.format(
            "Grade Report%n============%n" +
            "Students:  %d%n" +
            "Average:   %.2f%n" +
            "Highest:   %.2f%n" +
            "Lowest:    %.2f",
            students.size(),
            CalculationUtil.calculateAverage(grades),
            CalculationUtil.findHighest(grades),
            CalculationUtil.findLowest(grades)
        );
        JOptionPane.showMessageDialog(this, report, "Grade Report", JOptionPane.INFORMATION_MESSAGE);
    }
}
