// MahasiswaCRUD.java
// CRUD Mahasiswa dengan Swing + JDBC (MySQL)

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MahasiswaCRUD extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private JTextField tfNama, tfEmail, tfJurusan, tfSemester;
    private JButton btnTambah, btnUpdate, btnHapus, btnRefresh;

    // Konfigurasi DB
    private static final String DB_URL = "jdbc:mysql://localhost:3306/kampus?serverTimezone=UTC";
    private static final String DB_USER = "root"; // ganti sesuai user MySQL
    private static final String DB_PASS = "";     // ganti sesuai password MySQL

    public MahasiswaCRUD() {
        setTitle("CRUD Mahasiswa");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Table
        model = new DefaultTableModel(new String[]{"ID", "Nama", "Email", "Jurusan", "Semester"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Form Input
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        tfNama = new JTextField();
        tfEmail = new JTextField();
        tfJurusan = new JTextField();
        tfSemester = new JTextField();

        formPanel.add(new JLabel("Nama:"));
        formPanel.add(tfNama);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(tfEmail);
        formPanel.add(new JLabel("Jurusan:"));
        formPanel.add(tfJurusan);
        formPanel.add(new JLabel("Semester:"));
        formPanel.add(tfSemester);

        // Tombol
        btnTambah = new JButton("Tambah");
        btnUpdate = new JButton("Update");
        btnHapus = new JButton("Hapus");
        btnRefresh = new JButton("Refresh");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnTambah);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnHapus);
        buttonPanel.add(btnRefresh);

        add(scrollPane, BorderLayout.CENTER);
        add(formPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        // Event tombol
        btnTambah.addActionListener(e -> tambahMahasiswa());
        btnUpdate.addActionListener(e -> updateMahasiswa());
        btnHapus.addActionListener(e -> hapusMahasiswa());
        btnRefresh.addActionListener(e -> loadData());

        loadData();
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    private void loadData() {
        model.setRowCount(0);
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM mahasiswa")) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("email"),
                    rs.getString("jurusan"),
                    rs.getInt("semester")
                });
            }
        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }

    private void tambahMahasiswa() {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO mahasiswa (nama, email, jurusan, semester) VALUES (?, ?, ?, ?)")) {

            ps.setString(1, tfNama.getText());
            ps.setString(2, tfEmail.getText());
            ps.setString(3, tfJurusan.getText());
            ps.setInt(4, Integer.parseInt(tfSemester.getText()));

            ps.executeUpdate();
            clearForm();
            loadData();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void updateMahasiswa() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Pilih data yang akan diupdate!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "UPDATE mahasiswa SET nama=?, email=?, jurusan=?, semester=? WHERE id=?")) {

            ps.setString(1, tfNama.getText());
            ps.setString(2, tfEmail.getText());
            ps.setString(3, tfJurusan.getText());
            ps.setInt(4, Integer.parseInt(tfSemester.getText()));
            ps.setInt(5, id);

            ps.executeUpdate();
            clearForm();
            loadData();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void hapusMahasiswa() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Pilih data yang akan dihapus!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM mahasiswa WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();
            clearForm();
            loadData();
        } catch (SQLException e) {
            showError(e.getMessage());
        }
    }

    private void clearForm() {
        tfNama.setText("");
        tfEmail.setText("");
        tfJurusan.setText("");
        tfSemester.setText("");
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MahasiswaCRUD().setVisible(true));
    }
}
