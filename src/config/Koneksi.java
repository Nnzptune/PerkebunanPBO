/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            try {
                String url = "jdbc:mysql://localhost:3306/pbo_2310010311";
                String user = "root"; // ganti sesuai konfigurasi MySQL kamu
                String pass = "";     // isi password MySQL kalau ada
                conn = DriverManager.getConnection(url, user, pass);
            } catch (SQLException e) {
                System.err.println("Koneksi gagal: " + e.getMessage());
                throw e;
            }
        }
        return conn;
    }
}
