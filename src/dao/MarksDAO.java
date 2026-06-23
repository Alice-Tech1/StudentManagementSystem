package dao;

import database.DBConnection;
import model.Marks;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class MarksDAO {

    public boolean saveMarks(Marks m) {

        String sql =
        "INSERT INTO marks(student_id,subject,marks,total,average,grade)"
        + " VALUES(?,?,?,?,?,?)";

        try {

            Connection conn = DBConnection.getConnection();

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, m.getStudentId());
            pst.setString(2, m.getSubject());
            pst.setDouble(3, m.getMarks());
            pst.setDouble(4, m.getTotal());
            pst.setDouble(5, m.getAverage());
            pst.setString(6, m.getGrade());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return false;
        }
    }
}