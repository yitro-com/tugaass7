package tugas;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StudentControllerGUI extends JFrame {
    private StudentInputHandler inputHandler = new StudentInputHandler();
    private final StudentService service;

    private JTextField tfNpm, tfName, tfGpa, tfSearch;
    private JTextArea taOutput;
    private JLabel lblStatus;

    public StudentControllerGUI(StudentService service) {
        this.service = service;
        initUI();
    }

    private void initUI() {
        setTitle("Manajemen Mahasiswa");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5,5));

        // ===== FORM INPUT =====
        JPanel form = new JPanel(new GridLayout(4,2,5,5));
        tfNpm = new JTextField();
        tfName = new JTextField();
        tfGpa = new JTextField();

        form.add(new JLabel("NIM"));
        form.add(tfNpm);
        form.add(new JLabel("Nama"));
        form.add(tfName);
        form.add(new JLabel("Grade Point Average (IPK)"));
        form.add(tfGpa);

        JButton btnAdd = new JButton("Tambah");
        JButton btnUpdate = new JButton("Update");

        form.add(btnAdd);
        form.add(btnUpdate);

        add(form, BorderLayout.NORTH);

        // ===== OUTPUT =====
        taOutput = new JTextArea();
        taOutput.setEditable(false);
        add(new JScrollPane(taOutput), BorderLayout.CENTER);

        // ===== BOTTOM =====
        JPanel bottom = new JPanel(new BorderLayout());

        JPanel searchPanel = new JPanel();
        tfSearch = new JTextField(10);
        JButton btnSearchNpm = new JButton("Cari NIM");
        JButton btnSearchName = new JButton("Cari Nama");
        JButton btnList = new JButton("List Semua");

        searchPanel.add(tfSearch);
        searchPanel.add(btnSearchNpm);
        searchPanel.add(btnSearchName);
        searchPanel.add(btnList);

        lblStatus = new JLabel(" ");
        bottom.add(searchPanel, BorderLayout.NORTH);
        bottom.add(lblStatus, BorderLayout.SOUTH);

        add(bottom, BorderLayout.SOUTH);

        // ===== EVENT =====
        btnAdd.addActionListener(e -> addStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnSearchNpm.addActionListener(e -> searchByNpm());
        btnSearchName.addActionListener(e -> searchByName());
        btnList.addActionListener(e -> listAll());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ================= LOGIC =================

    private void addStudent() {
        try {
            service.createStudent(
                    tfNpm.getText(),
                    tfName.getText(),
                    Double.parseDouble(tfGpa.getText())
            );
            success("Mahasiswa berhasil ditambahkan");
        } catch (Exception e) {
            error(e.getMessage());
        }
    }

    private void updateStudent() {
        try {
            boolean ok = service.updateStudent(
                    tfNpm.getText(),
                    tfName.getText(),
                    Double.parseDouble(tfGpa.getText())
            );
            if (ok) success("Update berhasil");
            else error("Mahasiswa tidak ditemukan");
        } catch (Exception e) {
            error(e.getMessage());
        }
    }

    private void listAll() {
        List<Student> list = service.getAllSorted();
        showList(list);
    }

    private void searchByNpm() {
        Student s = service.findByNpm(tfSearch.getText());
        taOutput.setText(s == null ? "Tidak ditemukan" : s.toString());
    }

    private void searchByName() {
        List<Student> list = service.searchByName(tfSearch.getText());
        showList(list);
    }

    // ================= HELPER =================

    private void showList(List<Student> list) {
        if (list.isEmpty()) {
            taOutput.setText("Data kosong");
        } else {
            taOutput.setText("");
            list.forEach(s -> taOutput.append(s + "\n"));
        }
    }

    private void success(String msg) {
        lblStatus.setForeground(Color.GREEN);
        lblStatus.setText("✔ " + msg);
    }

    private void error(String msg) {
        lblStatus.setForeground(Color.RED);
        lblStatus.setText("❌ " + msg);
    }
}
