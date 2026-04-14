package com.gradetracker;

import java.util.List;

public class StudentService {
    public void addStudent(Student student) {
        DatabaseUtil.insertStudent(student);
    }

    public List<Student> getAllStudents() {
        return DatabaseUtil.getAllStudents();
    }

    public List<Student> searchByName(String query) {
        return DatabaseUtil.searchByName(query);
    }

    public boolean deleteByName(String name) {
        return DatabaseUtil.deleteByName(name);
    }
}
