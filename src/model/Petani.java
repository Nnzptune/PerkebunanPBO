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

public class Petani {
    private Connection conn;

    public Petani() {
        try {
            conn = Koneksi.getConnection();
            if (conn != null) {
                System.out.println("Koneksi dari Petani berhasil!");
            }
        } catch (Exception e) {
            System.out.println("Gagal Koneksi dari Petani: " + e.getMessage());
        }
    }

    // Tambah data petani
    public void tambahPetani(String nama, String alamat, String noTelp) {
        String sql = "INSERT INTO petani (nama_petani, alamat, no_telp) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nama);
            stmt.setString(2, alamat);
            stmt.setString(3, noTelp);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data petani berhasil ditambahkan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menambah data petani: " + e.getMessage());
        }
    }

    // Ubah data petani
    public void ubahPetani(int id, String nama, String alamat, String noTelp) {
        String sql = "UPDATE petani SET nama_petani=?, alamat=?, no_telp=? WHERE id_petani=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nama);
            stmt.setString(2, alamat);
            stmt.setString(3, noTelp);
            stmt.setInt(4, id);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data petani berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data petani: " + e.getMessage());
        }
    }

    // Hapus data petani
    public void hapusPetani(int id) {
        String sql = "DELETE FROM petani WHERE id_petani=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data petani berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data petani: " + e.getMessage());
        }
    }

    // Tampilkan semua data petani
    public DefaultTableModel tampilPetani() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Petani");
        model.addColumn("Nama Petani");
        model.addColumn("Alamat");
        model.addColumn("No. Telepon");

        String sql = "SELECT * FROM petani";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id_petani"),
                    rs.getString("nama_petani"),
                    rs.getString("alamat"),
                    rs.getString("no_telp")
                };
                model.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menampilkan data petani: " + e.getMessage());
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
