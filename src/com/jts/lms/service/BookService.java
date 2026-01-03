package com.jts.lms.service;

import com.jts.lms.dao.BookDao;
import com.jts.lms.dao.StudentDao;
import com.jts.lms.dto.Book;
import com.jts.lms.dto.BookingDetails;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class BookService {
    Scanner sc = new Scanner(System.in);
    BookDao dao = new BookDao();

    public void searchBySrNo(Connection conn) throws SQLException, ClassNotFoundException {
        System.out.print("Enter SrNo of book: ");
        int srNo = sc.nextInt();

        Book book = dao.getBookBySrNo(conn, srNo);

        if(book != null){
            System.out.println("======= Book Details =======");
            System.out.println("SrNo: " + book.getSrNo());
            System.out.println("BookName: " + book.getBookName());
            System.out.println("AuthorName: " + book.getAuthorName());
            System.out.println("BookQty: " + book.getBookQty());

        }
        else{
            System.out.println("No Book Found for SrNo: " + srNo);
        }
    }

    public void searchByAuthorName(Connection conn) throws SQLException, ClassNotFoundException {
        System.out.print("Enter Author Name of book: ");
        String authorName = sc.nextLine();

        Book book = dao.getBookByAuthorName(conn, authorName);

        if(book != null){
            System.out.println("======= Book Details =======");
            System.out.println("SrNo: " + book.getSrNo());
            System.out.println("BookName: " + book.getBookName());
            System.out.println("AuthorName: " + book.getAuthorName());
            System.out.println("BookQty: " + book.getBookQty());

        }
        else{
            System.out.println("No Book Found for Author Name: " + authorName);
        }
    }

    public void addBook(Connection conn) throws SQLException, ClassNotFoundException {
        System.out.print("Enter Serial No of book: ");
        int srNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Name of book: ");
        String bookName = sc.nextLine();

        System.out.print("Enter Author Name of book: ");
        String authorName = sc.nextLine();

        System.out.print("Enter Book Qty of book: ");
        int bookQty = sc.nextInt();
        sc.nextLine();

        Book book = dao.searchBySrNoOrBookName(conn, authorName, srNo);

        if (book != null ) {
            System.out.println("Book details already exists!, try with another book.");
            return;
        }

        Book input = new Book();
        input.setSrNo(srNo);
        input.setBookName(bookName);
        input.setAuthorName(authorName);
        input.setBookQty(bookQty);

        dao.saveBook(conn, input);
    }

    public void getAllBooks(Connection conn) throws SQLException, ClassNotFoundException {
        List<Book> books = dao.getAllBooks(conn);

        System.out.println("+-----------+-----------------+-------------+---------+");
        System.out.println("|Book Sr No | Name            | Author Name | Book Qty|");
        System.out.println("+-----------+-----------------+-------------+---------+");

      for (Book book : books) {
            System.out.printf("|%-10s |%-16s |%-12s |%-14d",book.getSrNo(),book.getBookName(),book.getAuthorName(),book.getBookQty());
            System.out.println();
        }
    }

    public void updateBookQty(Connection conn) throws SQLException, ClassNotFoundException {
        System.out.print("Enter Serial No of book: ");
        int srNo = sc.nextInt();
        sc.nextLine();

        Book book = dao.getBookBySrNo(conn, srNo);

        if(book == null){
            System.out.println("No Book Found for SrNo: " + srNo);
            return;
        }

        System.out.print("Enter Book Qty of book: ");
        int bookQty = sc.nextInt();
        sc.nextLine();

        Book input = new Book();
        input.setSrNo(srNo);
        input.setBookQty(book.getBookQty() +  bookQty);

        dao.updateBookQty(conn, input);
    }

    public void checkOutBook(Connection conn) throws SQLException, ClassNotFoundException {
        StudentDao dao = new StudentDao();

        System.out.print("Enter Registration No:  ");
        String regNo = sc.nextLine();

        boolean isExist = dao.getStudentByRegno(conn, regNo);
        if(!isExist){
            System.out.println("Student is not Registered!");
            return;
        }

        getAllBooks(conn);

        System.out.print("Enter Serial No of book to checkout: ");
        int srNo = sc.nextInt();

        BookDao bookDao = new BookDao();
        Book book = bookDao.getBookBySrNo(conn, srNo);

        if(book == null){
            System.out.println("No Book Found for SrNo: " + srNo);
            return;
        }

        book.setBookQty(book.getBookQty() - 1);

        int id = dao.getStudentByRegno_(conn, regNo);

        dao.saveBookingDetails(conn, id, book.getId(), 1);
        bookDao.updateBookQty(conn, book);

    }

    public void checkInBook(Connection conn) throws SQLException, ClassNotFoundException {
        StudentDao dao = new StudentDao();

        System.out.print("Enter Registration No:  ");
        String regNo = sc.nextLine();

        boolean isExist = dao.getStudentByRegno(conn, regNo);
        if(!isExist){
            System.out.println("Student is not Registered!");
            return;
        }

        int id = dao.getStudentByRegno_(conn, regNo);
        List<BookingDetails> bookingDetails = dao.getBookingDetailsId(conn, id);

        System.out.println("+--------+-----------------+----------------+");
        System.out.println("| Id     | Book Name       | Author Name    |");
        System.out.println("+--------+-----------------+----------------+");
        bookingDetails.stream().forEach(b -> {
            System.out.printf("%-12d %-12s %-12s",b.getSrNo(), b.getBookName(), b.getAuthorName());
            System.out.println();
        });
            System.out.println("Enter Serial No of book to Check In: ");
            int srNo = sc.nextInt();

            BookingDetails filterDetails = bookingDetails.stream().filter(bd -> bd.getSrNo() == srNo).findAny().orElse(null);

            BookDao bookDao = new BookDao();
            Book book = bookDao.getBookBySrNo(conn, srNo);
            book.setBookQty(book.getBookQty() + 1);

            bookDao.updateBookQty(conn, book);
            dao.deleteBook(conn,  filterDetails.getId());
    }
}
