package dao;

import bean.Student;
import bean.TestListStudent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TestListStudentDao extends Dao {
    protected String baseSql = "SELECT STUDENT.NAME, SUBJECT.NAME, TEST.SUBJECT_CD, TEST.NO, TEST.POINT FROM TEST JOIN SUBJECT ON TEST.SUBJECT_CD = SUBJECT.CD JOIN STUDENT ON TEST.STUDENT_NO = STUDENT.NO";

    public List<TestListStudent> postFilter(ResultSet rs) {
        List<TestListStudent> list = new ArrayList<>();
        try {
            while (rs.next()) {
                TestListStudent s = new TestListStudent();
                s.setSubjectName(rs.getString("subject.name"));
                s.setSubjectCd(rs.getString("subject_cd"));
                s.setNum(rs.getInt("no"));
                s.setPoint(rs.getInt("point"));
                list.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<TestListStudent> filter(Student student) {
        List<TestListStudent> list = new ArrayList<>();
        try (Connection con = getConnection()) {
            String sql = baseSql + " WHERE STUDENT_NO = ?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, student.getNo());
            ResultSet rs = st.executeQuery();
            list = postFilter(rs);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}