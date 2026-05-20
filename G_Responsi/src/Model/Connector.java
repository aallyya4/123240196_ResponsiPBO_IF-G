/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Lab Informatika
 */
public class Connector {
    private static String jdbc_driver = "com.sql.cj.jdbc.Driver";
    private static String nama_db = "inventory_db";
    private static String url_db = "jdbc:mysql://localhost:3306/" + nama_db;
    private static String user = "root";
    private static String pw = "";
    
    static Connection conn;
    
    public static Connection Connect(){
        try{
            Class.forName(jdbc_driver);
            
            conn = DriverManager.getConnection(url_db, user, pw);
            System.out.println("Koneksi Berhasil");
        } catch(ClassNotFoundException | SQLException e){
            System.out.println("Koneksi Gagal Terhubung" + e.getLocalizedMessage());
        }
        return conn;
    }
    
}
