package forms;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class Dashboard extends JFrame {

    // ===== COLOR PALETTE =====
    private final Color PRIMARY = new Color(37, 99, 235);
    private final Color DARK = new Color(15, 23, 42);
    private final Color MENU_GREEN = new Color(0, 70, 40);
    private final Color TEXT_DARK = new Color(30, 41, 59);

    public Dashboard() {

        setTitle("INES School Management System");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= HEADER =================
        JPanel header = new JPanel();
        header.setBackground(DARK);
        header.setPreferredSize(new Dimension(1200, 80));

        JLabel title = new JLabel("INES SCHOOL MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        header.add(title);

        // ================= SIDEBAR =================
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(260, 700));
        sidebar.setBackground(MENU_GREEN);
        sidebar.setLayout(new GridLayout(8, 1, 8, 8));

        JLabel logo = new JLabel("🎓 INES SCHOOL");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setHorizontalAlignment(SwingConstants.CENTER);

        JButton btnReg = createButton("📘 Register Student");
        JButton btnUpdate = createButton("✏ Update Student");
        JButton btnSearch = createButton("🔍 Search Student");
        JButton btnMarks = createButton("📝 Marks Entry");
        JButton btnView = createButton("👨‍🎓 View Students");
        JButton btnReports = createButton("📊 Reports");
        JButton btnLogout = createButton("🚪 Logout");

        sidebar.add(logo);
        sidebar.add(btnReg);
        sidebar.add(btnUpdate);
        sidebar.add(btnSearch);
        sidebar.add(btnMarks);
        sidebar.add(btnView);
        sidebar.add(btnReports);
        sidebar.add(btnLogout);

        // ================= CENTER (BACKGROUND IMAGE ONLY) =================
        JPanel center = new JPanel() {

            private Image bg = new ImageIcon(
                    getClass().getResource("/images/postg.png")
            ).getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };

        center.setLayout(null);
        center.setOpaque(false);

        // ================= WELCOME TEXT =================
        JLabel welcome = new JLabel("Welcome to INES School Management System");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcome.setForeground(TEXT_DARK);
        welcome.setBounds(40, 20, 900, 40);

        JLabel subtitle = new JLabel(
                "Manage students, marks and reports from one central dashboard."
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(TEXT_DARK);
        subtitle.setBounds(40, 60, 900, 30);

        // ================= INFO PANEL (GLASS EFFECT) =================
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(null);
        infoPanel.setBackground(new Color(255, 255, 255, 160)); // transparent white
        infoPanel.setBounds(40, 110, 900, 250);
        infoPanel.setBorder(new CompoundBorder(
                new LineBorder(PRIMARY, 2),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel dashboardTitle = new JLabel("System Overview");
        dashboardTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        dashboardTitle.setForeground(PRIMARY);
        dashboardTitle.setBounds(30, 20, 300, 30);

        JTextArea infoText = new JTextArea(
                "The Student Management System helps administrators manage:\n\n" +
                "• Student Registration\n" +
                "• Student Records\n" +
                "• Marks Entry\n" +
                "• Student Search\n" +
                "• Reports Generation\n\n" +
                "Use the menu on the left to access each module quickly."
        );

        infoText.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        infoText.setForeground(TEXT_DARK);
        infoText.setBackground(new Color(255, 255, 255, 0));
        infoText.setEditable(false);
        infoText.setBounds(30, 60, 820, 150);

        infoPanel.add(dashboardTitle);
        infoPanel.add(infoText);

        // ================= HIGHLIGHT =================
        JPanel highlight = new JPanel();
        highlight.setBackground(new Color(37, 99, 235, 180));
        highlight.setBounds(40, 390, 900, 70);

        highlight.setLayout(new BorderLayout());

        JLabel highlightText = new JLabel(
                "Excellence • Innovation • Integrity",
                SwingConstants.CENTER
        );

        highlightText.setForeground(Color.WHITE);
        highlightText.setFont(new Font("Segoe UI", Font.BOLD, 20));

        highlight.add(highlightText);

        // ================= FOOTER (UNCHANGED AS REQUESTED) =================
        JPanel footerBox = new JPanel();
        footerBox.setBackground(DARK);   // KEEP ORIGINAL
        footerBox.setBounds(40, 490, 900, 70);

        JLabel footerText = new JLabel("INES School Management System © 2026");
        footerText.setForeground(Color.WHITE);
        footerText.setFont(new Font("Segoe UI", Font.BOLD, 18));

        footerBox.add(footerText);

        // ================= ADD COMPONENTS =================
        center.add(welcome);
        center.add(subtitle);
        center.add(infoPanel);
        center.add(highlight);
        center.add(footerBox);

        add(header, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(center, BorderLayout.CENTER);

        // ================= EVENTS =================
        btnReg.addActionListener(e -> openForm("RegistrationForm"));
        btnUpdate.addActionListener(e -> openForm("UpdateStudentForm"));
        btnSearch.addActionListener(e -> openForm("SearchStudentForm"));
        btnMarks.addActionListener(e -> openForm("MarksForm"));

        btnView.addActionListener(e -> {
            try {
                new ViewStudents().setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        btnReports.addActionListener(e -> openForm("ReportsForm"));

        btnLogout.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                dispose();
                new LoginForm().setVisible(true);
            }
        });

        setVisible(true);
    }

    // ================= BUTTON STYLE =================
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(0, 90, 50));
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    // ================= OPEN FORM =================
    private void openForm(String formName) {
        try {
            Class<?> clazz = Class.forName("forms." + formName);
            JFrame frame = (JFrame) clazz.getDeclaredConstructor().newInstance();
            frame.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    formName + " not found!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}