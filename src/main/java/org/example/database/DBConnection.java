package org.example.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:postgresql://db.vjljvljyobtyynhddjgo.supabase.co:5432/postgres";

    private static final String USER = "postgres";

    // Replace with your own Supabase database password
    private static final String PASSWORD = "@LoginSystem@123";

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (SQLException e) {

            e.printStackTrace();
            return null;
        }
    }
}