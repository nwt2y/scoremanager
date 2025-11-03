package scoremanager.main;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.School;
import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

public class SubjectListAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
    	HttpSession session = req.getSession();
        Teacher teacher = (Teacher)session.getAttribute("user");

        School school = teacher.getSchool();

        SubjectDao subjectdao = new SubjectDao();
        List<Subject> subjectList = subjectdao.filter(school);


        req.setAttribute("subjects", subjectList);

        req.getRequestDispatcher("subject_list.jsp").forward(req, res);
    }
}