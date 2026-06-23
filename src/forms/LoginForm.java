package forms;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;

    public LoginForm() {

        setTitle("Student Management System - Login");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout());

        // ================= HEADER =================
        JPanel header = new JPanel();
        header.setBackground(new Color(25, 118, 210));

        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        header.add(title);

        // ================= CENTER =================
        JPanel center = new JPanel(null);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(180, 120, 100, 30);

        txtUser = new JTextField();
        txtUser.setBounds(280, 120, 200, 30);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(180, 170, 100, 30);

        txtPass = new JPasswordField();
        txtPass.setBounds(280, 170, 200, 30);

        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(220, 250, 120, 35);
        loginBtn.setBackground(new Color(46, 125, 50));
        loginBtn.setForeground(Color.WHITE);

        JButton exitBtn = new JButton("EXIT");
        exitBtn.setBounds(360, 250, 120, 35);
        exitBtn.setBackground(Color.RED);
        exitBtn.setForeground(Color.WHITE);

        center.add(lblUser);
        center.add(txtUser);
        center.add(lblPass);
        center.add(txtPass);
        center.add(loginBtn);
        center.add(exitBtn);

        // ================= FOOTER =================
        JPanel footer = new JPanel();
        footer.setBackground(new Color(25, 118, 210));

        JLabel foot = new JLabel("© 2026 Student Management System");
        foot.setForeground(Color.WHITE);
        footer.add(foot);

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);
        main.add(footer, BorderLayout.SOUTH);

        add(main);

        // ================= ACTIONS =================
        loginBtn.addActionListener(e -> login());

        exitBtn.addActionListener(e -> System.exit(0));
    }

    private void login() {

        String user = txtUser.getText();
        String pass = String.valueOf(txtPass.getPassword());

        if (user.equals("admin") && pass.equals("1234")) {

            JOptionPane.showMessageDialog(this, "Login Successful");

            Dashboard dash = new Dashboard();
            dash.setVisible(true);

            this.dispose();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid username or password");
        }
    }

    public static void main(String[] args) {
        new LoginForm().setVisible(true);
    }
}