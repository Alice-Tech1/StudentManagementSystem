package dao;

import database.DBConnection;
import model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public boolean addStudent(Student s) {

        String sql = "INSERT INTO students VALUES(?,?,?,?,?,?,?,?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, s.getStudentId());
            pst.setString(2, s.getFirstName());
            pst.setString(3, s.getLastName());
            pst.setString(4, s.getGender());
            pst.setString(5, s.getDob());
            pst.setString(6, s.getStudentClass());
            pst.setString(7, s.getAddress());
            pst.setString(8, s.getPhone());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public List<Student> getAllStudents() {

        List<Student> list = new ArrayList<>();

        try {

            Connection conn = DBConnection.getConnection();

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {

                Student s = new Student();

                s.setStudentId(rs.getString("student_id"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setGender(rs.getString("gender"));
                s.setDob(rs.getString("dob"));
                s.setStudentClass(rs.getString("student_class"));
                s.setAddress(rs.getString("address"));
                s.setPhone(rs.getString("phone"));

                list.add(s);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return list;
    }
}