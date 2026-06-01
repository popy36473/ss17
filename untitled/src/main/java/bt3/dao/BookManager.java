package bt3.dao;

import bt3.db.DBUtility;
import bt3.entity.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookManager {

    public boolean addBook(Book book) {
        boolean flag = false;

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            if (isDuplicateBook(book.getTitle(), book.getAuthor())) {
                System.out.println("This book already exists with the same title and author.");
                return false;
            }

            con = DBUtility.openConnection();

            String sql = "INSERT INTO books(title, author, published_year, price) VALUES (?, ?, ?, ?)";
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPublishedYear());
            pstmt.setDouble(4, book.getPrice());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                flag = true;
            }

        } catch (SQLException e) {
            System.out.println("Add book error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return flag;
    }

    public boolean updateBook(int id, Book book) {
        boolean flag = false;

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            if (!isBookExists(id)) {
                System.out.println("Book does not exist.");
                return false;
            }

            con = DBUtility.openConnection();

            String sql = "UPDATE books SET title = ?, author = ?, published_year = ?, price = ? WHERE id = ?";
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPublishedYear());
            pstmt.setDouble(4, book.getPrice());
            pstmt.setInt(5, id);

            int result = pstmt.executeUpdate();

            if (result > 0) {
                flag = true;
            }

        } catch (SQLException e) {
            System.out.println("Update book error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, pstmt, con);
        }

        return flag;
    }

    public boolean deleteBook(int id) {
        boolean flag = false;

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            if (!isBookExists(id)) {
                System.out.println("Book does not exist.");
                return false;
            }

            con = DBUtility.openConnection();

            String sql = "DELETE FROM books WHERE id = ?";
            pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, id);

            int result = pstmt.executeUpdate();

            if (result > 0) {
                flag = true;
            }

        } catch (SQLException e) {
            System.out.println("Delete book error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, pstmt, con);
        }

        return flag;
    }

    public List<Book> findBooksByAuthor(String author) {
        List<Book> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            String sql = "SELECT * FROM books WHERE LOWER(author) LIKE LOWER(?) ORDER BY id";
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, "%" + author + "%");

            rs = pstmt.executeQuery();

            while (rs.next()) {
                Book book = new Book();

                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setPublishedYear(rs.getInt("published_year"));
                book.setPrice(rs.getDouble("price"));

                list.add(book);
            }

        } catch (SQLException e) {
            System.out.println("Find books by author error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return list;
    }

    public List<Book> listAllBooks() {
        List<Book> list = new ArrayList<>();

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            String sql = "SELECT * FROM books ORDER BY id";
            pstmt = con.prepareStatement(sql);

            rs = pstmt.executeQuery();

            while (rs.next()) {
                Book book = new Book();

                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setPublishedYear(rs.getInt("published_year"));
                book.setPrice(rs.getDouble("price"));

                list.add(book);
            }

        } catch (SQLException e) {
            System.out.println("List books error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return list;
    }

    private boolean isDuplicateBook(String title, String author) {
        boolean exists = false;

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            String sql = "SELECT id FROM books WHERE LOWER(title) = LOWER(?) AND LOWER(author) = LOWER(?)";
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, title);
            pstmt.setString(2, author);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                exists = true;
            }

        } catch (SQLException e) {
            System.out.println("Check duplicate book error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return exists;
    }

    private boolean isBookExists(int id) {
        boolean exists = false;

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            String sql = "SELECT id FROM books WHERE id = ?";
            pstmt = con.prepareStatement(sql);

            pstmt.setInt(1, id);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                exists = true;
            }

        } catch (SQLException e) {
            System.out.println("Check book exists error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, pstmt, con);
        }

        return exists;
    }
}