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

public class Tanaman {
    private Connection conn;
    
public Tanaman() {
    try {
        conn = Koneksi.getConnection();
        if (conn != null) {
            System.out.println("Koneksi dari Tanaman berhasil!");
        }
    } catch (Exception e) {
        System.out.println("Gagal konek dari Tanaman: " + e.getMessage());
    }
}

    
    // ➕ Tambah data
    public void tambahTanaman(String nama, String jenis, int umur, double hasil) {
        String sql = "INSERT INTO tanaman (nama_tanaman, jenis_tanaman, umur_panen, hasil_per_hektar) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nama);
            stmt.setString(2, jenis);
            stmt.setInt(3, umur);
            stmt.setDouble(4, hasil);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data tanaman berhasil ditambahkan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menambah data: " + e.getMessage());
        }
    }
    
    // ✏️ Ubah data
    public void ubahTanaman(int id, String nama, String jenis, int umur, double hasil) {
        String sql = "UPDATE tanaman SET nama_tanaman=?, jenis_tanaman=?, umur_panen=?, hasil_per_hektar=? WHERE id_tanaman=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nama);
            stmt.setString(2, jenis);
            stmt.setInt(3, umur);
            stmt.setDouble(4, hasil);
            stmt.setInt(5, id);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data tanaman berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
        }
    }
    
    // ❌ Hapus data
    public void hapusTanaman(int id) {
        String sql = "DELETE FROM tanaman WHERE id_tanaman=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data tanaman berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }
    
    // 📋 Tampilkan semua data (untuk JTable)
    public DefaultTableModel tampilTanaman() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama Tanaman");
        model.addColumn("Jenis Tanaman");
        model.addColumn("Umur Panen");
        model.addColumn("Hasil per Hektar");
        
        String sql = "SELECT * FROM tanaman";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_tanaman"),
                    rs.getString("nama_tanaman"),
                    rs.getString("jenis_tanaman"),
                    rs.getInt("umur_panen"),
                    rs.getDouble("hasil_per_hektar")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menampilkan data: " + e.getMessage());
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
