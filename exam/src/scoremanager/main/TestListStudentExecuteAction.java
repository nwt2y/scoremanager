package scoremanager.main;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Student;
import bean.TestListStudent;
import dao.StudentDao;
import dao.TestListStudentDao;
import tool.Action;

public class TestListStudentExecuteAction extends Action {
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
        req.setCharacterEncoding("UTF-8");

        String studentNo = req.getParameter("studentNo");

        List<TestListStudent> studentList = new ArrayList<>();
        String errorMessage = null;

        if (studentNo != null && !studentNo.isEmpty()) {
            StudentDao studentDao = new StudentDao();
            Student student = studentDao.get(studentNo);

            if (student != null) {
                TestListStudentDao dao = new TestListStudentDao();
                studentList = dao.filter(student);
                req.setAttribute("targetStudent", student);
            } else {
                // 学生番号が存在しない場合
                errorMessage = "成績情報が存在しませんでした";
            }
        }

        req.setAttribute("studentList", studentList);
        req.setAttribute("errorMessage", errorMessage);
        req.getRequestDispatcher("test_list_student.jsp").forward(req, res);
    }
}