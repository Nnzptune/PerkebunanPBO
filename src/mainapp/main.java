/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainapp;

import config.Koneksi;
import ui.frmMenuUtama;
import java.sql.Connection;

public class main {
    public static void main(String[] args) {
        try {
            Connection conn = Koneksi.getConnection();
            if (conn != null) {
                System.out.println("Database siap digunakan!");
            }
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan koneksi: " + e.getMessage());
        }
        // Jalankan tampilan GUI di EventQueue
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmMenuUtama().setVisible(true);
            }
        });
    }
}
    