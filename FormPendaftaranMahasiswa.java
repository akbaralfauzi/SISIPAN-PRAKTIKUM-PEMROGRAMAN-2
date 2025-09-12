import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FormPendaftaranMahasiswa extends JFrame {
    private JTextField tfNama, tfEmail;
    private JTextArea taAlamat;
    private JRadioButton rbLaki, rbPerempuan;
    private JCheckBox cbOlahraga, cbMusik, cbMembaca;
    private JComboBox<String> cbJurusan;
    private JList<String> listKeanggotaan;
    private JSlider sliderUsia;
    private JSpinner spinnerSemester;
    private JTable table;
    private DefaultTableModel tableModel;

    public FormPendaftaranMahasiswa() {
        setTitle("Form Pendaftaran Mahasiswa");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // MenuBar
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");
        JMenuItem menuReset = new JMenuItem("Reset");
        JMenuItem menuExit = new JMenuItem("Exit");

        menuReset.addActionListener(e -> resetForm());
        menuExit.addActionListener(e -> System.exit(0));

        menuFile.add(menuReset);
        menuFile.add(menuExit);
        menuBar.add(menuFile);
        setJMenuBar(menuBar);

        // Panel utama
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        // Nama
        panel.add(new JLabel("Nama:"));
        tfNama = new JTextField();
        panel.add(tfNama);

        // Email
        panel.add(new JLabel("Email:"));
        tfEmail = new JTextField();
        panel.add(tfEmail);

        // Alamat
        panel.add(new JLabel("Alamat:"));
        taAlamat = new JTextArea(3, 15);
        panel.add(new JScrollPane(taAlamat));

        // Jenis Kelamin
        panel.add(new JLabel("Jenis Kelamin:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rbLaki = new JRadioButton("Laki-laki");
        rbPerempuan = new JRadioButton("Perempuan");
        ButtonGroup bgGender = new ButtonGroup();
        bgGender.add(rbLaki);
        bgGender.add(rbPerempuan);
        genderPanel.add(rbLaki);
        genderPanel.add(rbPerempuan);
        panel.add(genderPanel);

        // Hobi
        panel.add(new JLabel("Hobi:"));
        JPanel hobbyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        cbOlahraga = new JCheckBox("Olahraga");
        cbMusik = new JCheckBox("Musik");
        cbMembaca = new JCheckBox("Membaca");
        hobbyPanel.add(cbOlahraga);
        hobbyPanel.add(cbMusik);
        hobbyPanel.add(cbMembaca);
        panel.add(hobbyPanel);

        // Jurusan
        panel.add(new JLabel("Jurusan:"));
        String[] jurusan = {"Informatika", "Sistem Informasi", "Teknik Elektro", "Manajemen"};
        cbJurusan = new JComboBox<>(jurusan);
        panel.add(cbJurusan);

        // Keanggotaan
        panel.add(new JLabel("Jenis Keanggotaan:"));
        String[] keanggotaan = {"Reguler", "Premium", "Gold", "Platinum"};
        listKeanggotaan = new JList<>(keanggotaan);
        panel.add(new JScrollPane(listKeanggotaan));

        // Usia (JSlider)
        panel.add(new JLabel("Usia:"));
        sliderUsia = new JSlider(15, 60, 20);
        sliderUsia.setMajorTickSpacing(5);
        sliderUsia.setPaintTicks(true);
        sliderUsia.setPaintLabels(true);
        panel.add(sliderUsia);

        // Semester (JSpinner)
        panel.add(new JLabel("Semester:"));
        spinnerSemester = new JSpinner(new SpinnerNumberModel(1, 1, 14, 1));
        panel.add(spinnerSemester);

        // Tombol Submit
        JButton btnSubmit = new JButton("Submit");
        btnSubmit.addActionListener(e -> tambahData());
        panel.add(btnSubmit);

        // Tabel output
        String[] kolom = {"Nama", "Email", "Alamat", "Gender", "Hobi", "Jurusan", "Keanggotaan", "Usia", "Semester"};
        tableModel = new DefaultTableModel(kolom, 0);
        table = new JTable(tableModel);

        // Layout utama
        setLayout(new BorderLayout());
        add(new JScrollPane(panel), BorderLayout.CENTER);
        add(new JScrollPane(table), BorderLayout.SOUTH);
    }

    private void resetForm() {
        tfNama.setText("");
        tfEmail.setText("");
        taAlamat.setText("");
        rbLaki.setSelected(false);
        rbPerempuan.setSelected(false);
        cbOlahraga.setSelected(false);
        cbMusik.setSelected(false);
        cbMembaca.setSelected(false);
        cbJurusan.setSelectedIndex(0);
        listKeanggotaan.clearSelection();
        sliderUsia.setValue(20);
        spinnerSemester.setValue(1);
    }

    private void tambahData() {
        String nama = tfNama.getText();
        String email = tfEmail.getText();
        String alamat = taAlamat.getText();
        String gender = rbLaki.isSelected() ? "Laki-laki" : rbPerempuan.isSelected() ? "Perempuan" : "";

        StringBuilder hobi = new StringBuilder();
        if (cbOlahraga.isSelected()) hobi.append("Olahraga ");
        if (cbMusik.isSelected()) hobi.append("Musik ");
        if (cbMembaca.isSelected()) hobi.append("Membaca ");

        String jurusan = (String) cbJurusan.getSelectedItem();
        String keanggotaan = listKeanggotaan.getSelectedValue();
        int usia = sliderUsia.getValue();
        int semester = (Integer) spinnerSemester.getValue();

        Object[] data = {nama, email, alamat, gender, hobi.toString(), jurusan, keanggotaan, usia, semester};
        tableModel.addRow(data);

        resetForm();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormPendaftaranMahasiswa().setVisible(true));
    }
}
