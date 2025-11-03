package scoremanager.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

public class SubjectCreateExecuteAction extends Action {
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

        // `Student` インスタンスを生成
        Subject subject = new Subject();
        subject.setCd(subjectCd);
        subject.setName(subjectName);
        subject.setSchool(teacher.getSchool());

        // `StudentDao` を使用してデータベースに保存
        SubjectDao subjectDao = new SubjectDao();
        boolean success = subjectDao.save(subject);

        // 結果の処理
        if (success) {
            response.sendRedirect("subject_create_done.jsp");
        } else {
            request.setAttribute("error", "登録に失敗しました");
            request.getRequestDispatcher("subject_form.jsp").forward(request, response);
        }
    }
}