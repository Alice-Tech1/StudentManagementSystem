package forms;

import database.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewStudents extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JTextField txtClass;

    public ViewStudents() {

        setTitle("View Students");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= TOP PANEL =================
        JPanel top = new JPanel();
        top.setBackground(new Color(0, 102, 204));

        JLabel title = new JLabel("STUDENTS RECORDS");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        top.add(title);

        // ================= TABLE =================
        model = new DefaultTableModel();

        table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(table);

        setAllColumns();

        // ================= BOTTOM PANEL =================
        JPanel bottom = new JPanel();

        txtClass = new JTextField(10);

        JButton btnLoadAll = new JButton("View All Students");
        JButton btnByClass = new JButton("View By Class");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnBack = new JButton("Back");

        // ================= BUTTON COLORS =================
        btnLoadAll.setBackground(new Color(0, 153, 76));
        btnLoadAll.setForeground(Color.WHITE);

        btnByClass.setBackground(new Color(0, 153, 76));
        btnByClass.setForeground(Color.WHITE);

        btnRefresh.setBackground(Color.BLACK);
        btnRefresh.setForeground(Color.WHITE);

        btnBack.setBackground(Color.BLACK);
        btnBack.setForeground(Color.WHITE);

        JButton[] buttons = {
                btnLoadAll,
                btnByClass,
                btnRefresh,
                btnBack
        };

        for (JButton btn : buttons) {
            btn.setFont(new Font("Arial", Font.BOLD, 12));
            btn.setFocusPainted(false);
            btn.setOpaque(true);
            btn.setBorderPainted(false);
        }

        bottom.add(new JLabel("Class:"));
        bottom.add(txtClass);
        bottom.add(btnLoadAll);
        bottom.add(btnByClass);
        bottom.add(btnRefresh);
        bottom.add(btnBack);

        // ================= ACTIONS =================

        btnLoadAll.addActionListener(e -> loadAllStudents());

        btnRefresh.addActionListener(e -> {
            txtClass.setText("");
            model.setRowCount(0);
            loadAllStudents();
        });

        btnByClass.addActionListener(e -> loadByClass());

        btnBack.addActionListener(e -> {
            dispose();
            new Dashboard().setVisible(true);
        });

        // ================= ADD COMPONENTS =================
        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // ================= AUTO LOAD =================
        loadAllStudents();
    }

    // ================= FULL COLUMNS =================
    private void setAllColumns() {

        model.setColumnCount(0);

        model.addColumn("Student ID");
        model.addColumn("First Name");
        model.addColumn("Last Name");
        model.addColumn("Gender");
        model.addColumn("DOB");
        model.addColumn("Class");
        model.addColumn("Address");
        model.addColumn("Phone");
    }

    // ================= CLASS COLUMNS =================
    private void setClassColumns() {

        model.setColumnCount(0);

        model.addColumn("Student ID");
        model.addColumn("First Name");
        model.addColumn("Last Name");
        model.addColumn("Class");
    }

    // ================= LOAD ALL STUDENTS =================
    private void loadAllStudents() {

        setAllColumns();
        model.setRowCount(0);

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM students";
            PreparedStatement pst = con.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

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

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage()
            );
        }
    }

    // ================= LOAD STUDENTS BY CLASS =================
    private void loadByClass() {

        String className = txtClass.getText().trim();

        if (className.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter class name!"
            );
            return;
        }

        setClassColumns();
        model.setRowCount(0);

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT student_id, first_name, last_name, class " +
                    "FROM students WHERE class = ?";

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setString(1, className);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getString("student_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("class")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage()
            );
        }
    }
}