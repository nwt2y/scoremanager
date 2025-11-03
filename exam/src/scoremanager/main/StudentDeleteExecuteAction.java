package scoremanager.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import tool.Action;

public class StudentDeleteExecuteAction extends Action {
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        // セッションから `Teacher` を取得
        Teacher teacher = (Teacher) request.getSession().getAttribute("user");

        if (teacher == null || !teacher.isAuthenticated()) {
            response.sendRedirect("login.jsp");
            return;
        }

        // フォームデータの取得
        String studentNo = request.getParameter("no");

        // `Student` インスタンスを生成
        Student student = new Student();
        student.setNo(studentNo);

        // `StudentDao` を使用してデータベースから削除
        StudentDao studentDao = new StudentDao();
        boolean success = studentDao.delete(studentNo);

        // 結果の処理
        if (success) {
            response.sendRedirect("student_delete_done.jsp");
        } else {
            request.setAttribute("error", "削除に失敗しました");
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}