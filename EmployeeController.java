package org.tk.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class EmployeeController{
    static String url="jdbc:postgresql://localhost:5432/postgres";
    static String username="postgres";
    static String password="1234";
    static Connection con=null;
    public Connection Connection() {
        try {
            con= DriverManager.getConnection(url, username, password);
            return con;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

