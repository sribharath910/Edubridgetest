package com.cambridge.jdbcexample;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        dao.addStudent(1, "Bharath", "bharath@gmail.com");
        dao.addStudent(2, "Sri", "sri@gmail.com");
        dao.addStudent(3, "Ram", "ram@gmail.com");
        dao.getStudentById(1);
        dao.getAllStudents();
        dao.updateStudentEmail(1, "sribharath@gmail.com");
        dao.deleteStudent(1);
    }
}