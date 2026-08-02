package org.example.main;

import org.example.dao.StudentDAO;
import org.example.dao.StudentDAOImpl;
import org.example.entity.Student;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAOImpl();

        Student student = dao.getStudentById(1);

        if (student != null) {

            student.setName("Madhu Sree");
            student.setDepartment("Information Technology");
            student.setPhone("9999999999");

            dao.updateStudent(student);

            System.out.println("Student Updated Successfully!");

        } else {

            System.out.println("Student not found!");

        }
    }
}