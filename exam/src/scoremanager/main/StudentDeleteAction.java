package scoremanager.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.School;
import bean.Teacher;
import dao.StudentDao;
import tool.Action;

public class StudentDeleteAction extends Action {

    @SuppressWarnings("unused")
	@Override
    public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {

        HttpSession session = request.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");

        // ログインチェック
        if (teacher == null || !teacher.isAuthenticated()) {
            response.sendRedirect("login.jsp");
            return;
        }

        // 学校情報取得
        School school = teacher.getSchool();

        // リクエストから学生番号を取得
        String studentNo = request.getParameter("no");

        if (studentNo == null || studentNo.trim().isEmpty()) {
            request.setAttribute("error", "学生番号が提供されていません");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        // 学生データ削除
        StudentDao dao = new StudentDao();
        boolean success = dao.delete(studentNo);

        if (success) {
            response.sendRedirect("student_delete_done.jsp");
        } else {
            request.setAttribute("error", "学生の削除に失敗しました");
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}