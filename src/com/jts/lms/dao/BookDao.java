package com.jts.lms.dao;

import com.jts.lms.dto.Book;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDao {
    public Book getBookBySrNo(Connection conn, int srNo) throws SQLException {
        String query = "select * from books where sr_no = ?";

        try (PreparedStatement ps = conn.prepareStatement(query);) {
            ps.setInt(1, srNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Book book = new Book();
                    book.setAuthorName(rs.getString("author_name"));
                    book.setBookName(rs.getString("book_name"));
                    book.setBookQty(rs.getInt("book_qty"));
                    book.setId(rs.getInt("book_id"));
                    book.setSrNo(rs.getInt("sr_no"));

                    return book;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public Book getBookByAuthorName(Connection conn, String authorName) throws SQLException {
        String query = "select * from books where author_name = ?";

        try(PreparedStatement ps = conn.prepareStatement(query);){
            ps.setString(1, authorName);

            try (ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    Book book = new Book();
                    book.setAuthorName(rs.getString("author_name"));
                    book.setBookName(rs.getString("book_name"));
                    book.setBookQty(rs.getInt("book_qty"));
                    book.setId(rs.getInt("book_id"));
                    book.setSrNo(rs.getInt("sr_no"));

                    return book;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public Book searchBySrNoOrBookName(Connection conn, String bookName, int srNo) throws SQLException {
        String query = "select * from books where author_name = ? or  sr_no = ?";

        try(PreparedStatement ps = conn.prepareStatement(query);){
            ps.setString(1, bookName);
            ps.setInt(2, srNo);

            try (ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    Book book = new Book();
                    book.setAuthorName(rs.getString("author_name"));
                    book.setBookName(rs.getString("book_name"));
                    book.setBookQty(rs.getInt("book_qty"));
                    book.setId(rs.getInt("book_id"));
                    book.setSrNo(rs.getInt("sr_no"));

                    return book;
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public void saveBook(Connection conn, Book book) throws SQLException {
        String query = "insert into books (sr_no, book_name, author_name, book_qty) values (?, ?, ?, ?)";

        try(PreparedStatement ps = conn.prepareStatement(query)){
            ps.setInt(1, book.getSrNo());
            ps.setString(2, book.getBookName());
            ps.setString(3, book.getAuthorName());
            ps.setInt(4, book.getBookQty());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book has been saved successfully!");
            }
            else  {
                System.out.println("Failed to save the book!");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public List<Book> getAllBooks(Connection conn) throws SQLException {
        String query = "select * from books";

        List<Book> books = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(query);) {
            try (ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    Book book = new Book();
                    book.setAuthorName(rs.getString("author_name"));
                    book.setBookName(rs.getString("book_name"));
                    book.setBookQty(rs.getInt("book_qty"));
                    book.setId(rs.getInt("book_id"));
                    book.setSrNo(rs.getInt("sr_no"));

                    books.add(book);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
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
}
