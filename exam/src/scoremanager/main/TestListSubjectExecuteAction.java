package scoremanager.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.School;
import bean.Subject;
import bean.Teacher;
import bean.TestListSubject;
import dao.SubjectDao;
import dao.TestListSubjectDao;
import tool.Action;

public class TestListSubjectExecuteAction extends Action {
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
        req.setCharacterEncoding("UTF-8");

        Teacher teacher = (Teacher) req.getSession().getAttribute("user");
        School school = teacher.getSchool();

     // ～前略～
        String entYearStr = req.getParameter("entYear");
        String classNum = req.getParameter("classNum");
        String subjectName = req.getParameter("subject");

        System.out.println("【DEBUG】entYearStr: " + entYearStr);
        System.out.println("【DEBUG】classNum: " + classNum);
        System.out.println("【DEBUG】subjectName: " + subjectName);

        Integer entYear = (entYearStr != null && !entYearStr.isEmpty()) ? Integer.parseInt(entYearStr) : null;

        // 入力チェック（すべて未入力のとき）
        if ((entYear == null) && (classNum == null || classNum.isEmpty()) && (subjectName == null || subjectName.isEmpty())) {
            req.setAttribute("errorMessage", "入学年度とクラスと科目を入力してください");
            req.setAttribute("subjectList", new ArrayList<>());
            req.setAttribute("entYear", entYearStr);
            req.setAttribute("classNum", classNum);
            req.setAttribute("subject", subjectName);
            req.setAttribute("subjectCd", "");
            req.getRequestDispatcher("test_list_student.jsp").forward(req, res);
            return;
        }

        // subjectCd の取得処理（変更なし）
        String subjectCd = null;
        try (Connection con = new SubjectDao().getConnection();
             PreparedStatement st = con.prepareStatement("SELECT cd FROM subject WHERE name = ?")) {
            st.setString(1, subjectName);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    subjectCd = rs.getString("cd");
                }
            }
            System.out.println("【DEBUG】取得した subjectCd: " + subjectCd);
        } catch (SQLException e) {
            System.err.println("【ERROR】科目コード取得中エラー: " + e.getMessage());
            e.printStackTrace();
        }

        // ～後略（以降は変更不要）～


        Subject subject = new Subject();
        subject.setName(subjectName != null ? subjectName : "");
        subject.setCd(subjectCd != null ? subjectCd : "");

        List<TestListSubject> subjectList = null;
        try {
            if (entYear != null || (classNum != null && !classNum.isEmpty()) ||
                (subjectName != null && !subjectName.isEmpty())) {
                TestListSubjectDao dao = new TestListSubjectDao();
                subjectList = dao.filter(entYear, classNum, subject, school);
            }

            if (subjectList != null) {
                System.out.println("【DEBUG】subjectList size: " + subjectList.size());
                for (TestListSubject tls : subjectList) {
                    System.out.println("【DEBUG】Student No: " + tls.getStudentNo());
                    System.out.println("【DEBUG】Point 1: " + tls.getPoint(1));
                    System.out.println("【DEBUG】Point 2: " + tls.getPoint(2));
                }
            } else {
                System.out.println("【DEBUG】subjectList is null");
            }

        } catch (Exception e) {
            System.err.println("【ERROR】データ取得中にエラーが発生: " + e.getMessage());
            e.printStackTrace();
        }

        // subjectListがnullの場合の対応
        if (subjectList == null) {
            System.out.println("【DEBUG】subjectList was null, creating empty list.");
            subjectList = new ArrayList<>();
        }

        // エラーメッセージをセット（検索条件があって、結果が空だった場合）
        if ((entYear != null || (classNum != null && !classNum.isEmpty()) ||
             (subjectName != null && !subjectName.isEmpty())) &&
            subjectList.isEmpty()) {
            req.setAttribute("errorMessage", "成績情報が存在しませんでした");
        }

        req.setAttribute("subjectList", subjectList);
        req.setAttribute("entYear", entYearStr);
        req.setAttribute("classNum", classNum);
        req.setAttribute("subject", subjectName);
        req.setAttribute("subjectCd", subjectCd);
        req.getRequestDispatcher("test_list_student.jsp").forward(req, res);
    }
}