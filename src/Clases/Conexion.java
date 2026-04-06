/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.sql.Connection;
import java.sql.DriverManager;


/**
 *
 * @author PC
 */
public class Conexion {
    
    public static Connection getConexion() {
        Connection con = null;
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=AppCitas;encrypt=true;trustServerCertificate=true";
            String user = "appcitas";
            String password = "admin2026";
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado a SQL Server");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
