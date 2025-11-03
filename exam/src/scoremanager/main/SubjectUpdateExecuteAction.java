package scoremanager.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

public class SubjectUpdateExecuteAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
	    req.setCharacterEncoding("UTF-8");

	    Teacher teacher = (Teacher) req.getSession().getAttribute("user");
	    String name = req.getParameter("name");
	    String cd = req.getParameter("cd");

	    // バリデーション: 科目名が未入力の場合はエラーページへ
	    if (name == null || name.trim().isEmpty()) {
	        req.setAttribute("message", "科目名を入力してください。");
	        req.getRequestDispatcher("subject_update.jsp").forward(req, res);
	        return;
	    }

	    // 科目情報の更新処理
	    Subject subject = new Subject();
	    subject.setCd(cd);
	    subject.setName(name);
	    subject.setSchool(teacher.getSchool());

	    boolean result = new SubjectDao().save(subject);

	    if (result) {
	        req.setAttribute("message", "更新が完了しました。");
	        req.getRequestDispatcher("subject_update_done.jsp").forward(req, res);
	    } else {
	        req.setAttribute("message", "更新に失敗しました。");
	        req.getRequestDispatcher("subject_update.jsp").forward(req, res);
	    }
	}
}