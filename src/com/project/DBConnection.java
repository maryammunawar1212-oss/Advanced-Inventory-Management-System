/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.project;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author al karam
 */
public class DBConnection {
    public static Connection connectDB() {
        
        try {
            String path = "C:/Users/Dell/Downloads/MyProjectDB.accdb";
            String url = "jdbc:ucanaccess://" + path;
            
            Connection conn = DriverManager.getConnection(url);
            return conn;
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Connection Failed: " + e.getMessage());
            return null;
        }
    }
}
