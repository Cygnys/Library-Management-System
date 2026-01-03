package com.jts.lms.dao;

import com.jts.lms.dto.Book;
import com.jts.lms.dto.BookingDetails;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {
    public boolean getStudentByRegno(Connection conn, String regNo) throws SQLException {
        String query = "select * from students where reg_num = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, regNo);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public int getStudentByRegno_(Connection conn, String regNo) throws SQLException {
        String query = "select * from students where reg_num = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, regNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) ;
                };
            }
        }
        return 0;
    }

    public void saveStudent(Connection conn, String studentName, String regNo) throws SQLException {
        String query = "insert into students (std_name, reg_num) values (?, ?)";

        try(PreparedStatement ps = conn.prepareStatement(query)){
            ps.setString(1, studentName);
            ps.setString(2, regNo);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student data has been saved successfully!");
            }
            else  {
                System.out.println("Failed to save the Student data!");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public void getAllStudent(Connection conn) throws SQLException {
        String query = "select * from students";

        System.out.println("+--------+-----------------+----------------+");
        System.out.println("| Id     | Student Name    | Registration no|");
        System.out.println("+--------+-----------------+----------------+");

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            try (ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    System.out.printf("|%-10d |%-16s |%-12s ",rs.getInt(1),rs.getString(2),rs.getString(3));
                    System.out.println();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void updateBookQty(Connection conn, Book book) throws SQLException {

        String query = "update books set book_qty = ? where book_id = ?";
        try(PreparedStatement ps = conn.prepareStatement(query)){
            ps.setInt(1, book.getBookQty());
            ps.setInt(2, book.getSrNo());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book has been saved successfully!");
            }
            else  {
                System.out.println("Failed to save the book!");
            }
        }
        return;
    }

    public void saveBookingDetails(Connection conn, int stdId, int bookId, int qty) throws SQLException {
        String query = "insert into booking_details (std_id, book_id, qty) values (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, stdId);
            ps.setInt(2, bookId);
            ps.setInt(3, qty);

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("Booking details has been saved successfully!");
            } else {
                System.out.println("Failed to save the Booking details!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<BookingDetails> getBookingDetailsId(Connection conn, int stdId) throws SQLException {
        String query = "SELECT * FROM booking_details bd " +
                        "INNER JOIN books b ON b.book_id = bd.book_id " +
                        "WHERE bd.std_id = ?";

        List<BookingDetails> bookingDetails = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, 1);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                BookingDetails bd = new BookingDetails();
                bd.setBookId(rs.getInt("book_id"));
                bd.setBookName(rs.getString("book_name"));
                bd.setAuthorName(rs.getString("author_name"));
                bd.setQty(rs.getInt("qty"));
                bd.setStdId(rs.getInt("std_id"));
                bd.setSrNo(rs.getInt("sr_no"));
                bookingDetails.add(bd);
            }
        }
        return bookingDetails;
    }

    public void deleteBook(Connection conn, int bookId) throws SQLException {
        String query = "delete from booking_details where id = ?";

        try(PreparedStatement ps = conn.prepareStatement(query)){
            ps.setInt(1, bookId);
            int affectedRows = ps.executeUpdate();
        }
    }
}
