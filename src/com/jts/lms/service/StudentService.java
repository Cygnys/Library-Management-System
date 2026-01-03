package com.jts.lms.service;

import com.jts.lms.dao.StudentDao;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentService {
    Scanner sc = new Scanner(System.in);
    StudentDao dao = new StudentDao();



    public void addStudent(Connection conn) throws SQLException, ClassNotFoundException {
        System.out.print("Enter Student Name : ");
        String studentName = sc.nextLine();

        System.out.print("Enter Student Registration no");
        String studentRegNo = sc.nextLine();

        boolean isStudentExist = dao.getStudentByRegno(conn, studentRegNo);

        if (isStudentExist) {
            System.out.println("Student details already exists!ad.");
            return;
        }
        dao.saveStudent(conn, studentName, studentRegNo);
    }

    public void getAllStudent(Connection conn) throws SQLException, ClassNotFoundException {

        StudentDao dao = new StudentDao();
        dao.getAllStudent(conn);


    }
}
