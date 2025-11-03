package dao;

import bean.School;
import bean.Student;
import bean.Subject;
import bean.Test;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TestDao extends Dao {

    private static final String BASE_SQL = "SELECT * FROM test";

    // 特定のテストを取得
    public Test get(Student student, Subject subject, School school, int no) throws Exception {
        String sql = BASE_SQL + " WHERE student_no=? AND subject_cd=? AND school_cd=? AND no=?";
        try (Connection con = getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, student.getNo());
            st.setString(2, subject.getCd());
            st.setString(3, school.getCd());
            st.setInt(4, no);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    Test result = new Test();
                    result.setStudent(student);
                    result.setSubject(subject);
                    result.setSchool(school);
                    result.setClassNum(rs.getString("class_num"));
                    result.setNo(rs.getInt("no"));
                    result.setPoint(rs.getInt("point"));
                    return result;
                }
            }
        }
        return null;
    }

    // 検索結果をリストとして取得
    protected List<Test> postFilter(ResultSet rs, School school) throws Exception {
        List<Test> list = new ArrayList<>();
        StudentDao studentDao = new StudentDao();
        while (rs.next()) {
            Test test = new Test();
            String studentNo = rs.getString("student_no");
            Student student = studentDao.get(studentNo);
            test.setStudent(student);

            Subject sub = new Subject();
            sub.setCd(rs.getString("subject_cd"));
            test.setSubject(sub);
            test.setSchool(school);
            test.setClassNum(rs.getString("class_num"));
            test.setNo(rs.getInt("no"));
            test.setPoint(rs.getInt("point"));

            list.add(test);
        }
        return list;
    }

    // フィルターでテストデータを取得
    public List<Test> filter(int entYear, String classNum, Subject subject, int num, School school) throws Exception {
        String sql = BASE_SQL + " WHERE class_num=? AND subject_cd=? AND no=? AND school_cd=?";
        try (Connection con = getConnection();
             PreparedStatement st = con.prepareStatement(sql)) {
            st.setString(1, classNum);
            st.setString(2, subject.getCd());
            st.setInt(3, num);
            st.setString(4, school.getCd());
            try (ResultSet rs = st.executeQuery()) {
                return postFilter(rs, school);
            }
        }
    }

    // テストデータを保存
    public boolean save(List<Test> list) throws Exception {
        try (Connection con = getConnection()) {
            for (Test test : list) {
                save(test, con);
            }
            return true;
        }
    }

    // 単体のテストデータを保存（UPDATE or INSERT）
    private boolean save(Test test, Connection con) throws Exception {
        // まず UPDATE を試みる
        String updateSql = "UPDATE test SET point=? WHERE student_no=? AND class_num=? AND subject_cd=? AND school_cd=? AND no=?";
        try (PreparedStatement st = con.prepareStatement(updateSql)) {
            st.setInt(1, test.getPoint());
            st.setString(2, test.getStudent().getNo());
            st.setString(3, test.getClassNum());
            st.setString(4, test.getSubject().getCd());
            st.setString(5, test.getSchool().getCd());
            st.setInt(6, test.getNo());

            int updated = st.executeUpdate();
            if (updated > 0) {
                return true; // 更新成功
            }
        }

        // データが存在しなければ INSERT を実行
        String insertSql = "INSERT INTO test (student_no, class_num, subject_cd, school_cd, no, point) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement st = con.prepareStatement(insertSql)) {
            st.setString(1, test.getStudent().getNo());
            st.setString(2, test.getClassNum());
            st.setString(3, test.getSubject().getCd());
            st.setString(4, test.getSchool().getCd());
            st.setInt(5, test.getNo());
            st.setInt(6, test.getPoint());
            return st.executeUpdate() > 0;
        }
    }
}
