package forms;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Random;

public class RegistrationForm extends JFrame {

    private JTextField txtId, txtFname, txtLname, txtDob,
            txtClass, txtAddress, txtPhone;

    private JRadioButton rMale, rFemale, rOther;
    private ButtonGroup genderGroup;

    private JComboBox<String> cmbCountryCode;

    public RegistrationForm() {

        setTitle("Student Registration");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(230, 240, 250));

        JLabel title = new JLabel("STUDENT REGISTRATION FORM");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(0, 51, 102));
        title.setBounds(180, 20, 600, 40);
        add(title);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(120, 80, 650, 500);
        panel.setBorder(BorderFactory.createLineBorder(new Color(0, 51, 102), 2));
        add(panel);

        txtId = new JTextField(generateId());
        txtId.setEditable(false);

        txtFname = new JTextField();
        txtLname = new JTextField();

        txtDob = new JTextField("YYYY/MM/DD");
        txtDob.setForeground(Color.GRAY);

        txtClass = new JTextField();
        txtAddress = new JTextField();
        txtPhone = new JTextField();

        // ================= ROWS =================
        addRow(panel, "Student ID", txtId, 20);
        addRow(panel, "First Name", txtFname, 70);
        addRow(panel, "Last Name", txtLname, 120);

        // ================= GENDER =================
        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(30, 170, 150, 25);
        lblGender.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lblGender);

        rMale = new JRadioButton("Male");
        rFemale = new JRadioButton("Female");
        rOther = new JRadioButton("Other");

        rMale.setBounds(200, 170, 80, 25);
        rFemale.setBounds(290, 170, 90, 25);
        rOther.setBounds(390, 170, 80, 25);

        rMale.setBackground(Color.WHITE);
        rFemale.setBackground(Color.WHITE);
        rOther.setBackground(Color.WHITE);

        genderGroup = new ButtonGroup();
        genderGroup.add(rMale);
        genderGroup.add(rFemale);
        genderGroup.add(rOther);

        panel.add(rMale);
        panel.add(rFemale);
        panel.add(rOther);

        // ================= DOB =================
        JLabel lblDob = new JLabel("Date of Birth");
        lblDob.setBounds(30, 220, 150, 25);
        lblDob.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lblDob);

        txtDob.setBounds(200, 220, 250, 25);
        panel.add(txtDob);

        addRow(panel, "Class", txtClass, 270);
        addRow(panel, "Address", txtAddress, 320);

        // ================= COUNTRY CODE (7+) =================
        JLabel lblCountry = new JLabel("Country Code");
        lblCountry.setBounds(30, 370, 150, 25);
        lblCountry.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lblCountry);

        cmbCountryCode = new JComboBox<>(new String[]{
                "+250 (Rwanda)",
                "+254 (Kenya)",
                "+256 (Uganda)",
                "+255 (Tanzania)",
                "+257 (Burundi)",
                "+243 (DR Congo)",
                "+234 (Nigeria)",
                "+27 (South Africa)"
        });

        cmbCountryCode.setBounds(200, 370, 250, 25);
        panel.add(cmbCountryCode);

        // ================= PHONE =================
        addRow(panel, "Phone (local number)", txtPhone, 420);

        // ================= BUTTONS =================
        JButton btnRegister = new JButton("REGISTER");
        JButton btnClear = new JButton("CLEAR");
        JButton btnBack = new JButton("BACK");

        btnRegister.setBounds(180, 600, 130, 40);
        btnClear.setBounds(350, 600, 130, 40);
        btnBack.setBounds(520, 600, 130, 40);

        btnRegister.setBackground(new Color(0, 153, 76));
        btnRegister.setForeground(Color.WHITE);

        btnClear.setBackground(new Color(0, 153, 76));
        btnClear.setForeground(Color.WHITE);

        btnBack.setBackground(Color.BLACK);
        btnBack.setForeground(Color.WHITE);

        add(btnRegister);
        add(btnClear);
        add(btnBack);

        btnRegister.addActionListener(e -> saveStudent());
        btnClear.addActionListener(e -> clearFields());

        btnBack.addActionListener(e -> {
            new Dashboard().setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    // ================= SAVE =================
    private void saveStudent() {

        try {

            String fname = txtFname.getText().trim();
            String lname = txtLname.getText().trim();
            String dobText = txtDob.getText().trim();
            String studentClass = txtClass.getText().trim();
            String address = txtAddress.getText().trim();
            String phone = txtPhone.getText().trim();

            if (fname.isEmpty() || lname.isEmpty()
                    || dobText.isEmpty()
                    || studentClass.isEmpty()
                    || address.isEmpty()
                    || phone.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please fill all fields.");
                return;
            }

            if (!fname.matches("[a-zA-Z]+")) {
                JOptionPane.showMessageDialog(this,
                        "First Name letters only");
                return;
            }

            if (!lname.matches("[a-zA-Z]+")) {
                JOptionPane.showMessageDialog(this,
                        "Last Name letters only");
                return;
            }

            // ================= GENDER =================
            String gender;
            if (rMale.isSelected()) gender = "Male";
            else if (rFemale.isSelected()) gender = "Female";
            else if (rOther.isSelected()) gender = "Other";
            else {
                JOptionPane.showMessageDialog(this,
                        "Please select gender.");
                return;
            }

            // ================= COUNTRY RULES =================
            String selected = cmbCountryCode.getSelectedItem().toString();
            String countryCode = selected.split(" ")[0];

            int requiredDigits;

            switch (countryCode) {

                case "+250": requiredDigits = 9; break;
                case "+254": requiredDigits = 9; break;
                case "+256": requiredDigits = 9; break;
                case "+255": requiredDigits = 9; break;
                case "+257": requiredDigits = 8; break;
                case "+243": requiredDigits = 9; break;
                case "+234": requiredDigits = 10; break;
                case "+27":  requiredDigits = 9; break;

                default:
                    JOptionPane.showMessageDialog(this,
                            "Unknown country code");
                    return;
            }

            if (!phone.matches("\\d{" + requiredDigits + "}")) {

                JOptionPane.showMessageDialog(this,
                        "Phone for " + countryCode +
                                " must be exactly " + requiredDigits + " digits");

                return;
            }

            // ================= DOB =================
            LocalDate dob;

            try {
                DateTimeFormatter formatter =
                        DateTimeFormatter.ofPattern("yyyy/MM/dd");

                dob = LocalDate.parse(dobText, formatter);

            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this,
                        "DOB must be YYYY/MM/DD");
                return;
            }

            if (dob.isAfter(LocalDate.now())) {
                JOptionPane.showMessageDialog(this,
                        "Future date not allowed bcs we're not reach in that year entered");
                return;
            }

            int age = Period.between(dob, LocalDate.now()).getYears();

            if (age < 18) {
                JOptionPane.showMessageDialog(this,
                        "Must be at least 18 years old and above");
                return;
            }

            Student s = new Student();
            s.setStudentId(txtId.getText());
            s.setFirstName(fname);
            s.setLastName(lname);
            s.setGender(gender);
            s.setDob(dobText);
            s.setStudentClass(studentClass);
            s.setAddress(address);
            s.setPhone(countryCode + phone);

            StudentDAO dao = new StudentDAO();

            if (dao.addStudent(s)) {

                JOptionPane.showMessageDialog(this,
                        "Student Registered Successfully!");

                clearFields();
                txtId.setText(generateId());

            } else {
                JOptionPane.showMessageDialog(this,
                        "Registration Failed");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    // ================= CLEAR =================
    private void clearFields() {

        txtFname.setText("");
        txtLname.setText("");
        txtDob.setText("YYYY/MM/DD");
        txtClass.setText("");
        txtAddress.setText("");
        txtPhone.setText("");

        genderGroup.clearSelection();
    }

    // ================= ID =================
    private String generateId() {
        return "STU" + (1000 + new Random().nextInt(9000));
    }

    // ================= HELPER =================
    private void addRow(JPanel panel,
                        String label,
                        JTextField field,
                        int y) {

        JLabel lbl = new JLabel(label);
        lbl.setBounds(30, y, 150, 25);
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lbl);

        field.setBounds(200, y, 250, 25);
        panel.add(field);
    }
}