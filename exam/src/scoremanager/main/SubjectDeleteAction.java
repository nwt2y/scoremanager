package scoremanager.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.School;
import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

public class SubjectDeleteAction extends Action {

    @Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {

        HttpSession session = request.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");

        if (teacher == null || !teacher.isAuthenticated()) {
            response.sendRedirect("login.jsp");
            return;
        }


        School school = teacher.getSchool();

        // ✅ フォームデータから科目コードを取得
        String subjectCd = request.getParameter("cd");

        if (subjectCd == null || subjectCd.isEmpty()) {
            request.setAttribute("error", "科目コードが提供されていません");
            request.getRequestDispatcher("subject_delete.jsp").forward(request, response);
            return;
        }

        SubjectDao dao=new SubjectDao();
        Subject subject = dao.get(subjectCd, school);

        if (subject == null) {
            request.setAttribute("error", "指定された科目が見つかりません");
            request.getRequestDispatcher("subject_delete.jsp").forward(request, response);
            return;
        }


        request.setAttribute("subject", subject);


        request.getRequestDispatcher("subject_delete.jsp").forward(request, response);
    }
}