package com.jts.lms.login;

import com.jts.lms.dao.DatabaseService;
import com.jts.lms.dao.LoginDao;
import com.jts.lms.dao.StudentDao;
import com.jts.lms.service.BookService;
import com.jts.lms.service.StudentService;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

class Menu{
    Scanner sc = new Scanner(System.in);

    private void searchBook(Connection conn) throws SQLException, ClassNotFoundException {
        BookService bookService = new BookService();
        System.out.println("1. Search by Book ID: ");
        System.out.println("2. Search by Author Name: ");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch(choice){
            case 1:
                bookService.searchBySrNo(conn);
                break;

            case 2:
                bookService.searchByAuthorName(conn);
                break;
        }
    }

    int choice;
    public void displayAdminMenu(Connection conn) throws SQLException, ClassNotFoundException {

        do{
            System.out.println("=================================================");
            System.out.println("1. Search a book");
            System.out.println("2. Add new book");
            System.out.println("3. Upgrade quantity of a book");
            System.out.println("4. Show all book");
            System.out.println("5. Register Student");
            System.out.println("6. Show all registered students");
            System.out.println("7. Exit from application");
            System.out.println("=================================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            BookService bookService = new BookService();
            StudentService  studentService = new StudentService();

            switch (choice){
                case 1:
                    searchBook(conn);
                    break;

                case 2:
                    bookService.addBook(conn);
                    break;

                case 3:
                    bookService.updateBookQty(conn);
                    break;

                case 4:
                    bookService.getAllBooks(conn);
                    break;

                case 5:
                    studentService.addStudent(conn);
                    break;

                case 6:
                    studentService.getAllStudent(conn);
                    break;

                case 7:
                    System.out.println("Thank you for using Library Management System.!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }while(choice!=7);
    }

    public void displayStudentMenu(Connection conn) throws SQLException, ClassNotFoundException {

        do{
            System.out.println("=================================================");
            System.out.println("1. Search a book");
            System.out.println("2. Check out book");
            System.out.println("3. Check in book");
            System.out.println("4. Exit from application");
            System.out.println("=================================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            BookService bookService = new BookService();
            StudentService  studentService = new StudentService();

            switch (choice){
                case 1:
                    searchBook(conn);
                    break;

                case 2:
                    bookService.checkOutBook(conn);
                    break;

                case 3:
                    bookService.checkInBook(conn);
                    break;

                case 4:
                    System.out.println("Thank you for using Library Management System.!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }while(choice!=4);
    }
}

public class LoginService {
    Scanner sc = new Scanner(System.in);

    public void doLogin() {
        System.out.print("Enter your username: ");
        String username = sc.nextLine();

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        try (Connection conn = DatabaseService.getConnection()){
            LoginDao loginDao = new LoginDao();
            String userType = loginDao.doLogin(conn, username, password);

            if  (userType == null) {
                System.out.println("Invalid username or password!");
                return;
            }

            System.out.println("Login successful! You logged in as " + userType + ". Please select from below options.");

            Menu menu = new Menu();
            if (userType.equalsIgnoreCase("admin")) {
                //display admin related menu

                menu.displayAdminMenu(conn);
            }
            else{
                //display Student related menu
                menu.displayStudentMenu(conn);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
