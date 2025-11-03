package scoremanager.main;

import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.School;
import bean.Subject;
import bean.Teacher;
import dao.ClassNumDao;
import dao.SubjectDao;
import tool.Action;

public class TestRegistAction extends Action {
    @Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        HttpSession session = request.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
        if (teacher == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        School school = teacher.getSchool();

        List<String> classList = new ClassNumDao().filter(school);
        request.setAttribute("class_list", classList);

        List<Subject> subjectList = new SubjectDao().filter(school);
        request.setAttribute("subject_list", subjectList);

        RequestDispatcher dispatcher = request.getRequestDispatcher("test_regist.jsp");
        dispatcher.forward(request, response);
    }
}
