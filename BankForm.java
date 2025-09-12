// File: BankForm.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankForm extends JFrame {
    private JTextField namaField, alamatField;
    private JList<String> tabunganList;
    private JSpinner transaksiSpinner, tanggalSpinner;
    private JPasswordField passwordField, confirmPasswordField;
    private JTextArea outputArea;

    public BankForm() {
        setTitle("Form Pendaftaran Nasabah Bank");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ==== MENU BAR ====
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");
        JMenuItem resetItem = new JMenuItem("Reset");
        JMenuItem exitItem = new JMenuItem("Exit");
        menu.add(resetItem);
        menu.add(exitItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // ==== FORM INPUT ====
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(8, 2, 5, 5));

        // Nama & Alamat
        formPanel.add(new JLabel("Nama:"));
        namaField = new JTextField();
        formPanel.add(namaField);

        formPanel.add(new JLabel("Alamat:"));
        alamatField = new JTextField();
        formPanel.add(alamatField);

        // Jenis Tabungan (JList)
        formPanel.add(new JLabel("Jenis Tabungan:"));
        String[] tabungan = {"Tabungan Reguler", "Tabungan Bisnis", "Tabungan Haji", "Tabungan Anak"};
        tabunganList = new JList<>(tabungan);
        tabunganList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScroll = new JScrollPane(tabunganList);
        formPanel.add(listScroll);

        // Jumlah Transaksi per Bulan (JSpinner)
        formPanel.add(new JLabel("Frekuensi Transaksi/Bulan:"));
        transaksiSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        formPanel.add(transaksiSpinner);

        // Password & Confirm Password
        formPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        formPanel.add(passwordField);

        formPanel.add(new JLabel("Confirm Password:"));
        confirmPasswordField = new JPasswordField();
        formPanel.add(confirmPasswordField);

        // Tanggal Lahir (JSpinner dengan DateModel)
        formPanel.add(new JLabel("Tanggal Lahir:"));
        tanggalSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(tanggalSpinner, "dd/MM/yyyy");
        tanggalSpinner.setEditor(dateEditor);
        formPanel.add(tanggalSpinner);

        add(formPanel, BorderLayout.CENTER);

        // ==== TOMBOL & OUTPUT ====
        JPanel buttonPanel = new JPanel();
        JButton daftarButton = new JButton("Daftar");
        buttonPanel.add(daftarButton);
        add(buttonPanel, BorderLayout.SOUTH);

        outputArea = new JTextArea(8, 40);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.NORTH);

        // ==== EVENT HANDLER ====
        daftarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nama = namaField.getText();
                String alamat = alamatField.getText();
                String tabungan = tabunganList.getSelectedValue();
                int transaksi = (Integer) transaksiSpinner.getValue();

                char[] pass = passwordField.getPassword();
                char[] confirmPass = confirmPasswordField.getPassword();

                String hasil = "=== Data Pendaftaran ===\n";
                hasil += "Nama: " + nama + "\n";
                hasil += "Alamat: " + alamat + "\n";
                hasil += "Jenis Tabungan: " + (tabungan != null ? tabungan : "-") + "\n";
                hasil += "Frekuensi Transaksi/Bulan: " + transaksi + "\n";
                hasil += "Tanggal Lahir: " + tanggalSpinner.getValue() + "\n";

                if (String.valueOf(pass).equals(String.valueOf(confirmPass))) {
                    hasil += "Password: Cocok ✅\n";
                } else {
                    hasil += "Password: Tidak cocok ❌\n";
                }

                outputArea.setText(hasil);
            }
        });

        // Menu Reset
        resetItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                namaField.setText("");
                alamatField.setText("");
                tabunganList.clearSelection();
                transaksiSpinner.setValue(1);
                passwordField.setText("");
                confirmPasswordField.setText("");
                outputArea.setText("");
            }
        });

        // Menu Exit
        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BankForm().setVisible(true);
        });
    }
}
