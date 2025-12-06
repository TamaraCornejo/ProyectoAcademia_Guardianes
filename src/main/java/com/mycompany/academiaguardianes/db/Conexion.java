/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.academiaguardianes.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author tamar
 */
public class Conexion 
{
    private static final String URL = "jdbc:mysql://localhost:3306/academia_guardianes";
    private static final String USER = "root";
    private static final String PASS = ""; //sin password
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
     }  
}
