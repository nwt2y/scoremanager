package scoremanager.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

public class SubjectDeleteExecuteAction extends Action {
    @Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        // セッションから `Teacher` を取得
        Teacher teacher = (Teacher) request.getSession().getAttribute("user");

        if (teacher == null || !teacher.isAuthenticated()) {
            response.sendRedirect("login.jsp");
            return;
        }

        // フォームデータの取得
        String subjectCd = request.getParameter("cd");
        String subjectName = request.getParameter("name");

        // `Subject` インスタンスを生成
        Subject subject = new Subject();
        subject.setCd(subjectCd);
        subject.setName(subjectName);
        subject.setSchool(teacher.getSchool());

        // `SubjectDao` を使用してデータベースから削除
        SubjectDao subjectDao = new SubjectDao();
        boolean success = subjectDao.delete(subject);

        // 結果の処理
        if (success) {
            response.sendRedirect("subject_delete_done.jsp");
        } else {
            request.setAttribute("error", "削除に失敗しました");
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}