package forms;

import database.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class SearchStudentForm extends JFrame {

    private JTextField txtId, txtName, txtClass;
    private JComboBox<String> cmbGender;
    private JTable table;
    private DefaultTableModel model;

    public SearchStudentForm() {

        setTitle("Search Student");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(235, 245, 255));

        // ================= TITLE =================
        JLabel title = new JLabel("SEARCH STUDENT");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 51, 102));
        title.setBounds(420, 20, 400, 40);
        add(title);

        // ================= PANEL =================
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(80, 80, 880, 220);
        panel.setBorder(BorderFactory.createLineBorder(new Color(0, 51, 102), 2));
        add(panel);

        txtId = new JTextField();
        txtName = new JTextField();
        txtClass = new JTextField();
        cmbGender = new JComboBox<>(new String[]{"Male", "Female"});

        addRow(panel, "Student ID", txtId, 20);
        addRow(panel, "Student Name", txtName, 70);
        addRow(panel, "Class", txtClass, 120);

        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(30, 170, 150, 25);
        lblGender.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lblGender);

        cmbGender.setBounds(180, 170, 250, 25);
        panel.add(cmbGender);

        // ================= BUTTONS =================
        JButton btnSearchId = new JButton("SEARCH");
        JButton btnSearchName = new JButton("SEARCH");
        JButton btnSearchClass = new JButton("SEARCH");
        JButton btnSearchGender = new JButton("SEARCH");

        JButton btnClear = new JButton("CLEAR");
        JButton btnBack = new JButton("BACK");

        // ===== BUTTON COLORS =====
        btnSearchId.setBackground(new Color(0, 153, 76));     // GREEN
        btnSearchName.setBackground(new Color(0, 153, 76));   // GREEN
        btnSearchClass.setBackground(new Color(0, 153, 76));  // GREEN
        btnSearchGender.setBackground(new Color(0, 153, 76)); // GREEN

        btnClear.setBackground(new Color(0, 153, 76));       // ORANGE
        btnBack.setBackground(Color.BLACK);          // RED

        // TEXT COLOR (WHITE)
        JButton[] buttons = {
                btnSearchId, btnSearchName, btnSearchClass,
                btnSearchGender, btnClear, btnBack
        };

        for (JButton b : buttons) {
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Arial", Font.BOLD, 12));
            b.setFocusPainted(false);
        }

        // POSITION
        btnSearchId.setBounds(650, 20, 120, 25);
        btnSearchName.setBounds(650, 70, 120, 25);
        btnSearchClass.setBounds(650, 120, 120, 25);
        btnSearchGender.setBounds(650, 170, 120, 25);

        btnClear.setBounds(400, 540, 120, 35);
        btnBack.setBounds(550, 540, 120, 35);

        panel.add(btnSearchId);
        panel.add(btnSearchName);
        panel.add(btnSearchClass);
        panel.add(btnSearchGender);

        add(btnClear);
        add(btnBack);

        // ================= TABLE =================
        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("First Name");
        model.addColumn("Last Name");
        model.addColumn("Gender");
        model.addColumn("DOB");
        model.addColumn("Class");
        model.addColumn("Address");
        model.addColumn("Phone");

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(80, 320, 880, 200);
        add(sp);

        // ================= ACTIONS =================
        btnSearchId.addActionListener(e -> searchById());
        btnSearchName.addActionListener(e -> searchByName());
        btnSearchClass.addActionListener(e -> searchByClass());
        btnSearchGender.addActionListener(e -> searchByGender());

        btnClear.addActionListener(e -> clearFields());

        btnBack.addActionListener(e -> {
            new Dashboard().setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    // ================= SEARCH METHODS =================
    private void searchById() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Student ID");
            return;
        }
        loadData("SELECT * FROM students WHERE student_id LIKE '%" + txtId.getText() + "%'");
    }

    private void searchByName() {
        if (txtName.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Student Name");
            return;
        }
        loadData("SELECT * FROM students WHERE first_name LIKE '%" + txtName.getText() +
                "%' OR last_name LIKE '%" + txtName.getText() + "%'");
    }

    private void searchByClass() {
        if (txtClass.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Class");
            return;
        }
        loadData("SELECT * FROM students WHERE class LIKE '%" + txtClass.getText() + "%'");
    }

    private void searchByGender() {
        String gender = cmbGender.getSelectedItem().toString();
        loadData("SELECT * FROM students WHERE gender='" + gender + "'");
    }

    // ================= LOAD DATA =================
    private void loadData(String query) {

        try {

            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);

            model.setRowCount(0);

            boolean found = false;

            while (rs.next()) {
                found = true;

                model.addRow(new Object[]{
                        rs.getString("student_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("gender"),
                        rs.getString("dob"),
                        rs.getString("class"),
                        rs.getString("address"),
                        rs.getString("phone")
                });
            }

            if (!found) {
                JOptionPane.showMessageDialog(
                        this,
                        "We do not have that student",
                        "No Result",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // ================= CLEAR =================
    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtClass.setText("");
        model.setRowCount(0);
    }

    // ================= HELPER =================
    private void addRow(JPanel panel, String label, JTextField field, int y) {

        JLabel lbl = new JLabel(label);
        lbl.setBounds(30, y, 150, 25);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lbl);

        field.setBounds(180, y, 250, 25);
        panel.add(field);
    }
}