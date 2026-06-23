package forms;

import database.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MarksForm extends JFrame {

    private JTextField txtId;

    private JTextField txtSubject1, txtSubject2, txtSubject3;
    private JTextField txtMarks1, txtMarks2, txtMarks3;

    private JTextField txtTotal, txtAverage, txtGrade;

    private boolean isSearched = false;

    public MarksForm() {

        setTitle("Marks Entry");

        // ✅ BIGGER WINDOW
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(235, 245, 255));

        // TITLE
        JLabel title = new JLabel("MARKS ENTRY FORM");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 51, 102));
        title.setBounds(280, 20, 400, 40);
        add(title);

        // ✅ BIGGER PANEL (IMPORTANT FIX)
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(120, 80, 650, 450); // increased height
        panel.setBorder(BorderFactory.createLineBorder(new Color(0, 51, 102), 2));
        add(panel);

        txtId = new JTextField();

        txtSubject1 = new JTextField();
        txtSubject2 = new JTextField();
        txtSubject3 = new JTextField();

        txtMarks1 = new JTextField();
        txtMarks2 = new JTextField();
        txtMarks3 = new JTextField();

        txtTotal = new JTextField();
        txtAverage = new JTextField();
        txtGrade = new JTextField();

        txtTotal.setEditable(false);
        txtAverage.setEditable(false);
        txtGrade.setEditable(false);

        // ID + SEARCH
        addRow(panel, "Student ID", txtId, 20);

        JButton btnSearch = new JButton("SEARCH");
        btnSearch.setBounds(460, 20, 120, 25);
        panel.add(btnSearch);

        // SUBJECTS
        addRow(panel, "Subject 1", txtSubject1, 70);
        addRow(panel, "Marks 1", txtMarks1, 110);

        addRow(panel, "Subject 2", txtSubject2, 150);
        addRow(panel, "Marks 2", txtMarks2, 190);

        addRow(panel, "Subject 3", txtSubject3, 230);
        addRow(panel, "Marks 3", txtMarks3, 270);

        // RESULTS (FIXED POSITION)
        addRow(panel, "Total", txtTotal, 320);
        addRow(panel, "Average", txtAverage, 360);
        addRow(panel, "Grade", txtGrade, 400);

        // BUTTONS (MOVE DOWN PROPERLY)
        JButton btnCalculate = new JButton("CALCULATE");
        JButton btnSave = new JButton("SAVE");
        JButton btnClear = new JButton("CLEAR");
        JButton btnBack = new JButton("BACK");

        btnCalculate.setBounds(120, 560, 130, 35);
        btnSave.setBounds(270, 560, 130, 35);
        btnClear.setBounds(420, 560, 130, 35);
        btnBack.setBounds(570, 560, 130, 35);

        // COLORS
        btnCalculate.setBackground(new Color(0, 153, 76)); 
        btnSave.setBackground(new Color(0, 153, 76));       // GREEN
        btnClear.setBackground(Color.BLACK);
        btnBack.setBackground(Color.BLACK);

        JButton[] buttons = {btnCalculate, btnSave, btnClear, btnBack};

        for (JButton b : buttons) {
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Arial", Font.BOLD, 12));
            b.setFocusPainted(false);
            add(b);
        }

        // ACTIONS
        btnSearch.addActionListener(e -> searchStudent());
        btnCalculate.addActionListener(e -> calculate());
        btnSave.addActionListener(e -> saveMarks());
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
                     "SELECT student_id FROM students WHERE student_id=?")) {

            pst.setString(1, txtId.getText());

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                isSearched = true;
                JOptionPane.showMessageDialog(this,
                        "Student Found ✔ You can now enter marks.");
            } else {
                isSearched = false;
                JOptionPane.showMessageDialog(this,
                        "Student Not Found ❌");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // ================= CALCULATE =================
    private void calculate() {

        if (!isSearched) {
            JOptionPane.showMessageDialog(this,
                    "ERROR: Search student first!");
            return;
        }

        try {

            double m1 = Double.parseDouble(txtMarks1.getText());
            double m2 = Double.parseDouble(txtMarks2.getText());
            double m3 = Double.parseDouble(txtMarks3.getText());

            double total = m1 + m2 + m3;
            double average = total / 3;

            String grade;

            if (average >= 80) grade = "A";
            else if (average >= 70) grade = "B";
            else if (average >= 60) grade = "C";
            else if (average >= 50) grade = "D";
            else grade = "F";

            txtTotal.setText(String.valueOf(total));
            txtAverage.setText(String.format("%.2f", average));
            txtGrade.setText(grade);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Enter valid marks!");
        }
    }

    // ================= SAVE =================
    private void saveMarks() {

        if (!isSearched) {
            JOptionPane.showMessageDialog(this,
                    "ERROR: Search student first!");
            return;
        }

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO marks(student_id, subject1, marks1, subject2, marks2, subject3, marks3, total, average, grade) VALUES(?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, txtId.getText());
            pst.setString(2, txtSubject1.getText());
            pst.setDouble(3, Double.parseDouble(txtMarks1.getText()));
            pst.setString(4, txtSubject2.getText());
            pst.setDouble(5, Double.parseDouble(txtMarks2.getText()));
            pst.setString(6, txtSubject3.getText());
            pst.setDouble(7, Double.parseDouble(txtMarks3.getText()));
            pst.setDouble(8, Double.parseDouble(txtTotal.getText()));
            pst.setDouble(9, Double.parseDouble(txtAverage.getText()));
            pst.setString(10, txtGrade.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Marks Saved Successfully ✔");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // ================= CLEAR =================
    private void clearFields() {

        txtId.setText("");

        txtSubject1.setText("");
        txtSubject2.setText("");
        txtSubject3.setText("");

        txtMarks1.setText("");
        txtMarks2.setText("");
        txtMarks3.setText("");

        txtTotal.setText("");
        txtAverage.setText("");
        txtGrade.setText("");

        isSearched = false;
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