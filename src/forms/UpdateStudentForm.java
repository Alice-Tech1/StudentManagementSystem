package forms;

import database.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class UpdateStudentForm extends JFrame {

    private JTextField txtId, txtFname, txtLname, txtDob,
            txtClass, txtAddress, txtPhone;

    private JRadioButton rMale, rFemale, rOther;
    private ButtonGroup genderGroup;

    private JComboBox<String> cmbCountryCode;

    private boolean isSearched = false;

    public UpdateStudentForm() {

        setTitle("Update Student");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(235, 245, 255));

        JLabel title = new JLabel("UPDATE STUDENT INFORMATION");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(0, 51, 102));
        title.setBounds(200, 20, 600, 40);
        add(title);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(120, 80, 650, 420);
        panel.setBorder(BorderFactory.createLineBorder(new Color(0, 51, 102), 2));
        add(panel);

        txtId = new JTextField();
        txtFname = new JTextField();
        txtLname = new JTextField();
        txtDob = new JTextField("yyyy/MM/dd");
        txtClass = new JTextField();
        txtAddress = new JTextField();
        txtPhone = new JTextField();

        addRow(panel, "Student ID", txtId, 20);

        JButton btnSearch = new JButton("SEARCH");
        btnSearch.setBounds(460, 20, 120, 25);
        panel.add(btnSearch);

        addRow(panel, "First Name", txtFname, 70);
        addRow(panel, "Last Name", txtLname, 120);

        // GENDER
        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(30, 170, 150, 25);
        panel.add(lblGender);

        rMale = new JRadioButton("Male");
        rFemale = new JRadioButton("Female");
        rOther = new JRadioButton("Other");

        rMale.setBounds(180, 170, 80, 25);
        rFemale.setBounds(260, 170, 90, 25);
        rOther.setBounds(350, 170, 80, 25);

        genderGroup = new ButtonGroup();
        genderGroup.add(rMale);
        genderGroup.add(rFemale);
        genderGroup.add(rOther);

        panel.add(rMale);
        panel.add(rFemale);
        panel.add(rOther);

        addRow(panel, "DOB", txtDob, 200);

        // COUNTRY CODE
        JLabel lblCountry = new JLabel("Country Code");
        lblCountry.setBounds(30, 240, 150, 25);
        panel.add(lblCountry);

        cmbCountryCode = new JComboBox<>(new String[]{
                "+250 Rwanda",
                "+254 Kenya",
                "+256 Uganda",
                "+255 Tanzania",
                "+257 Burundi",
                "+243 DRC",
                "+234 Nigeria",
                "+27 South Africa"
        });

        cmbCountryCode.setBounds(180, 240, 250, 25);
        panel.add(cmbCountryCode);

        // PHONE
        JLabel lblPhone = new JLabel("Phone Number");
        lblPhone.setBounds(30, 280, 150, 25);
        panel.add(lblPhone);

        txtPhone.setBounds(180, 280, 250, 25);
        panel.add(txtPhone);

        addRow(panel, "Class", txtClass, 320);
        addRow(panel, "Address", txtAddress, 360);

        // BUTTONS
        JButton btnUpdate = new JButton("UPDATE");
        JButton btnDelete = new JButton("DELETE");
        JButton btnClear = new JButton("CLEAR");
        JButton btnBack = new JButton("BACK");

        btnUpdate.setBounds(120, 520, 120, 35);
        btnDelete.setBounds(260, 520, 120, 35);
        btnClear.setBounds(400, 520, 120, 35);
        btnBack.setBounds(540, 520, 120, 35);

        btnUpdate.setBackground(new Color(0, 153, 76));
        btnUpdate.setForeground(Color.WHITE);

        btnDelete.setBackground(Color.BLACK);
        btnDelete.setForeground(Color.WHITE);

        btnClear.setBackground(new Color(0, 153, 76));
        btnClear.setForeground(Color.WHITE);

        btnBack.setBackground(Color.BLACK);
        btnBack.setForeground(Color.WHITE);

        add(btnUpdate);
        add(btnDelete);
        add(btnClear);
        add(btnBack);

        // ACTIONS
        btnSearch.addActionListener(e -> searchStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnClear.addActionListener(e -> clearFields());

        btnBack.addActionListener(e -> {
            new Dashboard().setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    // ================= SEARCH =================
    private void searchStudent() {

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(
                     "SELECT * FROM students WHERE student_id=?")) {

            pst.setString(1, txtId.getText());

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                txtFname.setText(rs.getString("first_name"));
                txtLname.setText(rs.getString("last_name"));
                txtDob.setText(rs.getString("dob"));
                txtClass.setText(rs.getString("class"));
                txtAddress.setText(rs.getString("address"));

                String fullPhone = rs.getString("phone");

                if (fullPhone.startsWith("+250")) {
                    cmbCountryCode.setSelectedItem("+250 Rwanda");
                    txtPhone.setText(fullPhone.substring(4));
                } else if (fullPhone.startsWith("+254")) {
                    cmbCountryCode.setSelectedItem("+254 Kenya");
                    txtPhone.setText(fullPhone.substring(4));
                } else if (fullPhone.startsWith("+256")) {
                    cmbCountryCode.setSelectedItem("+256 Uganda");
                    txtPhone.setText(fullPhone.substring(4));
                } else if (fullPhone.startsWith("+255")) {
                    cmbCountryCode.setSelectedItem("+255 Tanzania");
                    txtPhone.setText(fullPhone.substring(4));
                } else if (fullPhone.startsWith("+257")) {
                    cmbCountryCode.setSelectedItem("+257 Burundi");
                    txtPhone.setText(fullPhone.substring(4));
                } else if (fullPhone.startsWith("+243")) {
                    cmbCountryCode.setSelectedItem("+243 DRC");
                    txtPhone.setText(fullPhone.substring(4));
                } else if (fullPhone.startsWith("+234")) {
                    cmbCountryCode.setSelectedItem("+234 Nigeria");
                    txtPhone.setText(fullPhone.substring(4));
                } else if (fullPhone.startsWith("+27")) {
                    cmbCountryCode.setSelectedItem("+27 South Africa");
                    txtPhone.setText(fullPhone.substring(3));
                }

                String gender = rs.getString("gender");
                if (gender.equals("Male")) rMale.setSelected(true);
                else if (gender.equals("Female")) rFemale.setSelected(true);
                else rOther.setSelected(true);

                isSearched = true;

                JOptionPane.showMessageDialog(this,
                        "Student Found Successfully!");

            } else {
                isSearched = false;
                JOptionPane.showMessageDialog(this,
                        "Student Not Found!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // ================= DELETE (FIXED + DATABASE SAFE) =================
    private void deleteStudent() {

        if (!isSearched) {
            JOptionPane.showMessageDialog(this,
                    "❌ Please SEARCH student before deleting!");
            return;
        }

        String id = txtId.getText().trim();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to DELETE this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(
                     "DELETE FROM students WHERE student_id=?")) {

            pst.setString(1, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this,
                        "✅ Student deleted successfully from database!");
            } else {
                JOptionPane.showMessageDialog(this,
                        "❌ Student not found in database!");
            }

            clearFields();
            isSearched = false;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Database error: " + e.getMessage());
        }
    }

    // ================= UPDATE =================
    private void updateStudent() {

        if (!isSearched) {
            JOptionPane.showMessageDialog(this,
                    "❌ Search student first!");
            return;
        }

        try {

            String fname = txtFname.getText().trim();
            String lname = txtLname.getText().trim();

            String gender = rMale.isSelected() ? "Male"
                    : rFemale.isSelected() ? "Female" : "Other";

            String selected = cmbCountryCode.getSelectedItem().toString();
            String code = selected.split(" ")[0];

            String fullPhone = code + txtPhone.getText().trim();

            Connection conn = DBConnection.getConnection();

            PreparedStatement pst = conn.prepareStatement(
                    "UPDATE students SET first_name=?, last_name=?, gender=?, dob=?, class=?, address=?, phone=? WHERE student_id=?"
            );

            pst.setString(1, fname);
            pst.setString(2, lname);
            pst.setString(3, gender);
            pst.setString(4, txtDob.getText());
            pst.setString(5, txtClass.getText());
            pst.setString(6, txtAddress.getText());
            pst.setString(7, fullPhone);
            pst.setString(8, txtId.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Student Updated Successfully!");

            clearFields();
            isSearched = false;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // ================= CLEAR =================
    private void clearFields() {

        txtFname.setText("");
        txtLname.setText("");
        txtDob.setText("");
        txtClass.setText("");
        txtAddress.setText("");
        txtPhone.setText("");

        genderGroup.clearSelection();
        isSearched = false;
    }

    // ================= HELPER =================
    private void addRow(JPanel panel, String label, JTextField field, int y) {

        JLabel lbl = new JLabel(label);
        lbl.setBounds(30, y, 150, 25);
        panel.add(lbl);

        field.setBounds(180, y, 250, 25);
        panel.add(field);
    }
}