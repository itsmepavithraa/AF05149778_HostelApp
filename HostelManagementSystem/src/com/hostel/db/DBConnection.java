package com.hostel.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/hostel_db";
            String user = "root";
            String pass = "root"; // change if your mysql password different
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);
            return con;
        } 
        catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}