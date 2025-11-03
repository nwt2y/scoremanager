package scoremanager.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import tool.Action;

public class StudentUpdateExecuteAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
        req.setCharacterEncoding("UTF-8");

        Teacher teacher = (Teacher) req.getSession().getAttribute("user");

        String no = req.getParameter("no");
        String name = req.getParameter("name");
        String entYearStr = req.getParameter("entYear");
        String classNum = req.getParameter("classNum");
        String isAttendStr = req.getParameter("isAttend");

        int entYear = Integer.parseInt(entYearStr);
        boolean isAttend = Boolean.parseBoolean(isAttendStr);

        Student student = new Student();
        student.setNo(no);
        student.setName(name);
        student.setEntYear(entYear);
        student.setClassNum(classNum);
        student.setAttend(isAttend);
        student.setSchool(teacher.getSchool());

        boolean result = new StudentDao().save(student);

        if (result) {
            req.setAttribute("message", "更新が完了しました。");
            req.getRequestDispatcher("student_update_done.jsp").forward(req, res);
        } else {
            req.setAttribute("message", "更新に失敗しました。");
            req.getRequestDispatcher("student_update.jsp").forward(req, res);
        }
    }
}