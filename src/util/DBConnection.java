package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:postgresql://localhost:5432/studentdb";
        String username = "postgres";
        String password = "1Ndr@v0ch";   // change as per your system

        return DriverManager.getConnection(url, username, password);
    }
}

