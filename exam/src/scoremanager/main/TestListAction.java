package scoremanager.main;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Subject;
import bean.Teacher;
import dao.ClassNumDao;
import dao.SubjectDao;
import tool.Action;



public class TestListAction extends Action{
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception{
  Teacher teacher = (Teacher) req.getSession().getAttribute("user");
  List<String> list = new ClassNumDao().filter(teacher.getSchool());
  List<Subject> lst = new SubjectDao().filter(teacher.getSchool());
  req.getSession().setAttribute("classes", list);
  req.getSession().setAttribute("subjects", lst);
  req.getRequestDispatcher("test_list.jsp").forward(req, res);
    }
}