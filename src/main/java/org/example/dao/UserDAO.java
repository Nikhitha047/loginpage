package org.example.dao;

import org.example.database.DBConnection;
import org.example.model.User;

import java.sql.*;

public class UserDAO {

    // INSERT
    public void insertUser(User user) {

        String sql = "INSERT INTO users(username, password) VALUES(?, ?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("User inserted successfully.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEARCH (SELECT)
    public User searchUser(int id) {

        String sql = "SELECT * FROM users WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                User user = new User();

                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));

                return user;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // UPDATE
    public void updateUser(User user) {

        String sql = "UPDATE users SET username=?, password=? WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setInt(3, user.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("User updated successfully.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteUser(int id) {

        String sql = "DELETE FROM users WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("User deleted successfully.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}