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
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager; 
import net.sf.jasperreports.engine.JasperFillManager; 
import net.sf.jasperreports.engine.JasperPrint;
    import net.sf.jasperreports.engine.JasperReport;
    import net.sf.jasperreports.engine.design.JRDesignQuery; 
    import net.sf.jasperreports.engine.design.JasperDesign; 
    import net.sf.jasperreports.engine.xml.JRXmlLoader; 
    import net.sf.jasperreports.view.JasperViewer;

public class Lahan {
    private Connection conn;

    public Lahan() {
        try {
            conn = Koneksi.getConnection();
            if (conn != null) {
                System.out.println("Koneksi dari Lahan berhasil!");
            }
        } catch (Exception e) {
            System.out.println("Gagal koneksi dari Lahan: " + e.getMessage());
        }
    }

    // Tambah data
    public void tambahLahan(String lokasi, double luas, String jenisTanah) {
        String sql = "INSERT INTO lahan (lokasi, luas, jenis_tanah) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, lokasi);
            stmt.setDouble(2, luas);
            stmt.setString(3, jenisTanah);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data lahan berhasil ditambahkan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menambah data: " + e.getMessage());
        }
    }

    // Ubah data
    public void ubahLahan(int id, String lokasi, double luas, String jenisTanah) {
        String sql = "UPDATE lahan SET lokasi=?, luas=?, jenis_tanah=? WHERE id_lahan=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, lokasi);
            stmt.setDouble(2, luas);
            stmt.setString(3, jenisTanah);
            stmt.setInt(4, id);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data lahan berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data: " + e.getMessage());
        }
    }

    // Hapus data
    public void hapusLahan(int id) {
        String sql = "DELETE FROM lahan WHERE id_lahan=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data lahan berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data: " + e.getMessage());
        }
    }

    // Tampilkan data
    public DefaultTableModel tampilLahan() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Lokasi");
        model.addColumn("Luas");
        model.addColumn("Jenis Tanah");

        String sql = "SELECT * FROM lahan";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Object[] row = new Object[]{
                    rs.getInt("id_lahan"),
                    rs.getString("lokasi"),
                    rs.getDouble("luas"),
                    rs.getString("jenis_tanah")
                };
                model.addRow(row);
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
