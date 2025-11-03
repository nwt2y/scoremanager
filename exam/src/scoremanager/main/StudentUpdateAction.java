package scoremanager.main;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.School;
import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import tool.Action;

public class StudentUpdateAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
        String no = req.getParameter("no");


        if (req.getParameter("name") != null) {
            // --- 更新処理 ---

            String name = req.getParameter("name");
            String classNum = req.getParameter("class_num");
            boolean isAttend = req.getParameter("is_attend") != null;

            // 元の学生情報を取得
            Student student = new StudentDao().get(no);
            student.setName(name);
            student.setClassNum(classNum);
            student.setAttend(isAttend);

            // 更新実行
            new StudentDao().save(student);

            // 完了後のページへ
            req.getRequestDispatcher("student_update_done.jsp").forward(req, res);
            return;
        }

        // --- 表示処理（GET時） ---
        Teacher teacher = (Teacher) req.getSession().getAttribute("user");
        School school = teacher.getSchool();
        Student student = new StudentDao().get(no);

        List<String> classNums = new ClassNumDao().filter(teacher.getSchool());
        req.setAttribute("class_num_set", classNums);

        if (student != null &&
            student.getSchool() != null &&
            school.getCd() != null &&
            school.getCd().equals(student.getSchool().getCd())) {

            req.setAttribute("student", student);
            req.setAttribute("is_attend", student.getClassNum());
            req.getRequestDispatcher("student_update.jsp").forward(req, res);

        } else {
            req.getRequestDispatcher("error.jsp").forward(req, res);
        }
    }
}
