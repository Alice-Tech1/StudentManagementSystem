package forms;

import javax.swing.*;
import java.awt.*;

public class HomePage extends JFrame {

    public HomePage() {

        setTitle("Student Management System");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= HEADER =================
        JPanel header = new JPanel();
        header.setBackground(new Color(0, 51, 102));
        header.setPreferredSize(new Dimension(1000, 90));
        header.setLayout(new BorderLayout());

        // LEFT IMAGE (INES)
        ImageIcon logoIcon =
                new ImageIcon(getClass().getResource("/images/ines.png"));

        Image logoImg =
                logoIcon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);

        JLabel logo = new JLabel(new ImageIcon(logoImg));
        logo.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));

        header.add(logo, BorderLayout.WEST);

        // CENTER TITLE
        JLabel title = new JLabel("🎓 STUDENT MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        header.add(title, BorderLayout.CENTER);

        // RIGHT IMAGE (GRAD)
        ImageIcon gradIcon =
                new ImageIcon(getClass().getResource("/images/grad.png"));

        Image gradImg =
                gradIcon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);

        JLabel grad = new JLabel(new ImageIcon(gradImg));
        grad.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 20));

        header.add(grad, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ================= CENTER =================
        JPanel center = new JPanel();
        center.setBackground(new Color(245, 245, 245));
        center.setLayout(new BorderLayout());

        // ================= LEFT CONTENT =================
        JPanel left = new JPanel();
        left.setBackground(new Color(245, 245, 245));
        left.setLayout(null);

        JLabel welcome = new JLabel("WELCOME TO STUDENT MANAGEMENT SYSTEM");
        welcome.setFont(new Font("Arial", Font.BOLD, 24));
        welcome.setBounds(40, 80, 600, 40);

        JLabel desc = new JLabel("Manage Students, Marks, Reports and Academic Records Easily");
        desc.setFont(new Font("Arial", Font.PLAIN, 18));
        desc.setBounds(40, 130, 600, 30);

        JLabel feature1 = new JLabel("✔ Student Registration");
        feature1.setBounds(40, 190, 300, 30);
        feature1.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel feature2 = new JLabel("✔ Student Search");
        feature2.setBounds(40, 230, 300, 30);
        feature2.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel feature3 = new JLabel("✔ Marks Management");
        feature3.setBounds(40, 270, 300, 30);
        feature3.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel feature4 = new JLabel("✔ Reports Generation");
        feature4.setBounds(40, 310, 300, 30);
        feature4.setFont(new Font("Arial", Font.BOLD, 18));

        JButton loginBtn = new JButton("LOGIN NOW");
        loginBtn.setBounds(40, 380, 180, 50);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 18));
        loginBtn.setBackground(new Color(0, 153, 76));
        loginBtn.setForeground(Color.WHITE);

        left.add(welcome);
        left.add(desc);
        left.add(feature1);
        left.add(feature2);
        left.add(feature3);
        left.add(feature4);
        left.add(loginBtn);

        // ================= RIGHT IMAGE (TALL POSTG) =================
        JPanel right = new JPanel();
        right.setBackground(new Color(245, 245, 245));
        right.setLayout(new BorderLayout());
        right.setPreferredSize(new Dimension(380, 0));

        ImageIcon postgIcon =
                new ImageIcon(getClass().getResource("/images/postg.png"));

        Image postgImg =
                postgIcon.getImage().getScaledInstance(380, 600, Image.SCALE_SMOOTH);
        // 👆 increased height to extend downward

        JLabel postgLabel = new JLabel(new ImageIcon(postgImg));
        postgLabel.setHorizontalAlignment(SwingConstants.CENTER);

        right.add(postgLabel, BorderLayout.CENTER);

        // ================= ADD LEFT + RIGHT =================
        center.add(left, BorderLayout.CENTER);
        center.add(right, BorderLayout.EAST);

        add(center, BorderLayout.CENTER);

        // ================= FOOTER =================
        JPanel footer = new JPanel();
        footer.setBackground(new Color(0, 51, 102));
        footer.setPreferredSize(new Dimension(1000, 50));

        JLabel footerText =
                new JLabel("© 2026 Student Management System | Java Swing & MySQL");

        footerText.setForeground(Color.WHITE);

        footer.add(footerText);

        add(footer, BorderLayout.SOUTH);

        // ================= LOGIN ACTION =================
        loginBtn.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });
    }
}