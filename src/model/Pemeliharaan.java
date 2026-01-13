/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import config.Koneksi;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;
/**
 *
 * @author User
 */
public class Pemeliharaan {
    private Connection conn;

    public Pemeliharaan() {
        try {
            conn = Koneksi.getConnection();
            if (conn != null) {
                System.out.println("Koneksi dari Pemeliharaan berhasil!");
            }
        } catch (Exception e) {
            System.out.println("Gagal koneksi dari Pemeliharaan: " + e.getMessage());
        }
    }
    
    public void tambahPemeliharaan(int idTanaman, int idPetani, String tanggal, String kegiatan) {
        String sql = "INSERT INTO Pemeliharaan (id_tanaman, id_petani, tanggal, Kegiatan) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idTanaman);
            stmt.setInt(2, idPetani);
            stmt.setString(3, tanggal);
            stmt.setString(4, kegiatan);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Pemeliharaan berhasil ditambahkan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menambah data Pemeliharaan: " + e.getMessage());
        }
    }
    
    public void ubahPemeliharaan(int idPemeliharaan, int idTanaman, int idPetani, String tanggal, String kegiatan) {
        String sql = "UPDATE pemeliharaan SET id_tanaman=?, id_petani=?, tanggal=?, kegiatan=? WHERE id_pemeliharaan=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idTanaman);
            stmt.setInt(2, idPetani);
            stmt.setString(3, tanggal);
            stmt.setString(4, kegiatan);
            stmt.setInt(5, idPemeliharaan);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Pemeliharaan berhasil ditambahkan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menambah data Pemeliharaan: " + e.getMessage());
        }
    }
    
    public void hapusPemeliharaan(int id) {
        String sql = "DELETE FROM pemeliharaan WHERE id_pemeliharaan=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data pemeliharaan berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data pemeliharaan: " + e.getMessage());
        }
    }
    
    public DefaultTableModel tampilPemeliharaan() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Pemeliharaan");
        model.addColumn("ID Tanaman");
        model.addColumn("ID Petani");
        model.addColumn("Tanggal");
        model.addColumn("Kegiatan");

        String sql = "SELECT * FROM pemeliharaan";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Object[] row = new Object[]{
                    rs.getInt("id_pemeliharaan"),
                    rs.getInt("id_tanaman"),
                    rs.getInt("id_petani"),
                    rs.getString("tanggal"),
                    rs.getString("kegiatan")
                };
                model.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menampilkan data pemeliharaan: " + e.getMessage());
        }
        return model;
    }
    public void tampilLaporan(String laporanFile, String SQL){
        try {
          File file = new File (laporanFile);
          JasperDesign jasDes = JRXmlLoader.load(file);

           JRDesignQuery sqlQuery = new JRDesignQuery();
           sqlQuery.setText(SQL);
           jasDes.setQuery(sqlQuery);

           JasperReport JR = JasperCompileManager.compileReport(jasDes);
           JasperPrint JP = JasperFillManager.fillReport(JR,null,this.conn); 
           JasperViewer.viewReport(JP,false);
         } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.toString());       

         }
    }

}
