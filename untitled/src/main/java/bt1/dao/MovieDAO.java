package bt1.dao;

import bt1.db.DBUtility;
import bt1.entity.Movie;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO {

    public boolean addMovie(Movie movie) {
        boolean flag = false;

        Connection con = null;
        CallableStatement cstmt = null;

        try {
            con = DBUtility.openConnection();

            cstmt = con.prepareCall("CALL add_movie(?, ?, ?)");
            cstmt.setString(1, movie.getTitle());
            cstmt.setString(2, movie.getDirector());
            cstmt.setInt(3, movie.getYear());

            cstmt.execute();
            flag = true;

        } catch (SQLException e) {
            System.out.println("Add movie error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, cstmt, con);
        }

        return flag;
    }

    public List<Movie> listMovies() {
        List<Movie> list = new ArrayList<>();

        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            con = DBUtility.openConnection();

            stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT * FROM list_movies()");

            while (rs.next()) {
                Movie movie = new Movie();

                movie.setId(rs.getInt("id"));
                movie.setTitle(rs.getString("title"));
                movie.setDirector(rs.getString("director"));
                movie.setYear(rs.getInt("year"));

                list.add(movie);
            }

        } catch (SQLException e) {
            System.out.println("List movies error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(rs, stmt, con);
        }

        return list;
    }

    public boolean updateMovie(Movie movie) {
        boolean flag = false;

        Connection con = null;
        CallableStatement cstmt = null;

        try {
            con = DBUtility.openConnection();

            cstmt = con.prepareCall("CALL update_movie(?, ?, ?, ?)");
            cstmt.setInt(1, movie.getId());
            cstmt.setString(2, movie.getTitle());
            cstmt.setString(3, movie.getDirector());
            cstmt.setInt(4, movie.getYear());

            cstmt.execute();
            flag = true;

        } catch (SQLException e) {
            System.out.println("Update movie error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, cstmt, con);
        }

        return flag;
    }

    public boolean deleteMovie(int id) {
        boolean flag = false;

        Connection con = null;
        CallableStatement cstmt = null;

        try {
            con = DBUtility.openConnection();

            cstmt = con.prepareCall("CALL delete_movie(?)");
            cstmt.setInt(1, id);

            cstmt.execute();
            flag = true;

        } catch (SQLException e) {
            System.out.println("Delete movie error: " + e.getMessage());
        } finally {
            DBUtility.closeConnection(null, cstmt, con);
        }

        return flag;
    }
}