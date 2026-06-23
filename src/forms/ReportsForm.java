package forms;

import database.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReportsForm extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;

    private JButton btnStudentList;
    private JButton btnPerformance;
    private JButton btnPrint;
    private JButton btnBack;

    private JTextField txtSearch;

    private JLabel lblTotalStudents;
    private JLabel lblTotalMarks;
    private JLabel lblAverage;
    private JLabel lblDateTime;

    private boolean showingStudents = true;

    public ReportsForm() {

        setTitle("Student Management Reports");
        setSize(1300, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ================= HEADER =================
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(15, 23, 42)); // dark navy
        header.setPreferredSize(new Dimension(1300, 80));

        JLabel title = new JLabel("📊 STUDENT MANAGEMENT REPORTS", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        lblDateTime = new JLabel();
        lblDateTime.setForeground(Color.WHITE);
        lblDateTime.setFont(new Font("Segoe UI", Font.BOLD, 14));

        header.add(title, BorderLayout.CENTER);
        header.add(lblDateTime, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ================= TABLE =================
        model = new DefaultTableModel();
        table = new JTable(model);

        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JTableHeader th = table.getTableHeader();
        th.setFont(new Font("Segoe UI", Font.BOLD, 15));
        th.setBackground(new Color(37, 99, 235));
        th.setForeground(Color.WHITE);

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ================= STATS PANEL =================
        JPanel statsPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        statsPanel.setBackground(new Color(245, 245, 245));
        statsPanel.setPreferredSize(new Dimension(220, 0));

        lblTotalStudents = createCard("Total Students", "0", new Color(0, 70, 40)); // dark green
        lblTotalMarks = createCard("Total Marks", "0", new Color(0, 170, 90)); // green
        lblAverage = createCard("Average", "0.0", new Color(37, 99, 235)); // blue

        statsPanel.add(lblTotalStudents);
        statsPanel.add(lblTotalMarks);
        statsPanel.add(lblAverage);

        add(statsPanel, BorderLayout.WEST);

        // ================= BOTTOM PANEL =================
        JPanel bottom = new JPanel(new FlowLayout());
        bottom.setBackground(Color.WHITE);

        txtSearch = new JTextField(20);

        btnStudentList = createButton("Students", new Color(0, 70, 40)); // DARK GREEN
        btnPerformance = createButton("Performance", new Color(0, 170, 90)); // GREEN
        btnPrint = createButton("Print", Color.BLACK);
        btnBack = createButton("Back", Color.BLACK);

        bottom.add(new JLabel("Search: "));
        bottom.add(txtSearch);

        bottom.add(btnStudentList);
        bottom.add(btnPerformance);
        bottom.add(btnPrint);
        bottom.add(btnBack);

        add(bottom, BorderLayout.SOUTH);

        // ================= EVENTS =================
        btnStudentList.addActionListener(e -> {
            showingStudents = true;
            txtSearch.setText("");
            loadStudentListReport();
        });

        btnPerformance.addActionListener(e -> {
            showingStudents = false;
            txtSearch.setText("");
            loadPerformanceReport();
        });

        btnPrint.addActionListener(e -> printTable());

        btnBack.addActionListener(e -> {
            dispose();
            new Dashboard().setVisible(true);
        });

        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String text = txtSearch.getText();
                if (text.trim().isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }
        });

        startClock();
        loadStudentListReport();

        setVisible(true);
    }

    // ================= BUTTON =================
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ================= CARD =================
    private JLabel createCard(String title, String value, Color color) {
        JLabel lbl = new JLabel(
                "<html><center>" + title + "<br><h2>" + value + "</h2></center></html>",
                SwingConstants.CENTER
        );
        lbl.setOpaque(true);
        lbl.setBackground(color);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        return lbl;
    }

    // ================= STUDENT REPORT =================
    private void loadStudentListReport() {

        model.setRowCount(0);
        model.setColumnCount(0);

        model.addColumn("Student ID");
        model.addColumn("First Name");
        model.addColumn("Last Name");
        model.addColumn("Gender");
        model.addColumn("DOB");
        model.addColumn("Class");
        model.addColumn("Address");
        model.addColumn("Phone");

        int count = 0;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement("SELECT * FROM students");
                ResultSet rs = pst.executeQuery()
        ) {

            while (rs.next()) {
                count++;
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

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }

        lblTotalStudents.setText(
                "<html><center>Total Students<br><h2>" + count + "</h2></center></html>"
        );
    }

    // ================= PERFORMANCE REPORT =================
    private void loadPerformanceReport() {

        model.setRowCount(0);
        model.setColumnCount(0);

        model.addColumn("Student ID");
        model.addColumn("Subject 1");
        model.addColumn("Marks 1");
        model.addColumn("Subject 2");
        model.addColumn("Marks 2");
        model.addColumn("Subject 3");
        model.addColumn("Marks 3");
        model.addColumn("Total");
        model.addColumn("Average");
        model.addColumn("Grade");

        double totalMarks = 0;
        int count = 0;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement("SELECT * FROM marks");
                ResultSet rs = pst.executeQuery()
        ) {

            while (rs.next()) {
                count++;
                totalMarks += rs.getDouble("total");

                model.addRow(new Object[]{
                        rs.getString("student_id"),
                        rs.getString("subject1"),
                        rs.getDouble("marks1"),
                        rs.getString("subject2"),
                        rs.getDouble("marks2"),
                        rs.getString("subject3"),
                        rs.getDouble("marks3"),
                        rs.getDouble("total"),
                        rs.getDouble("average"),
                        rs.getString("grade")
                });
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }

        double avg = count == 0 ? 0 : totalMarks / count;

        lblTotalMarks.setText("<html><center>Total Marks<br><h2>" + totalMarks + "</h2></center></html>");
        lblAverage.setText("<html><center>Average<br><h2>" + String.format("%.2f", avg) + "</h2></center></html>");
    }

    // ================= CLOCK =================
    private void startClock() {
        Timer timer = new Timer(1000, e ->
                lblDateTime.setText(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date()))
        );
        timer.start();
    }

    // ================= PRINT =================
    private void printTable() {
        try {
            table.print();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Print Error: " + ex.getMessage());
        }
    }
}