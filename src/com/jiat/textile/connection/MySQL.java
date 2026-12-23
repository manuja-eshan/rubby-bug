/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jiat.textile.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

/**
 *
 * @author Manuja Eshan
 */
public class MySQL {
    private static Connection connection;
    
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/rubby_bug_db","root","Manuja84@web");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static ResultSet execute(String query) throws Exception{
        Statement statement = connection.createStatement();
        
        if(query.startsWith("SELECT")){
            return statement.executeQuery(query);
        }else{
            statement.executeUpdate(query);
            return null;
        }
        
    }
}
