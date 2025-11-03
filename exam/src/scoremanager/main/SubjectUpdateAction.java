package scoremanager.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

public class SubjectUpdateAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
        String cd = req.getParameter("cd");
        Teacher teacher = (Teacher) req.getSession().getAttribute("user");

        Subject subject = new SubjectDao().get(cd, teacher.getSchool());

        // 科目が削除されている場合
        if (subject == null) {
            req.setAttribute("message", "科目が存在していません。");
            req.setAttribute("messageType", "warning"); // メッセージタイプを設定
            req.getRequestDispatcher("subject_update.jsp").forward(req, res);
            return;
        }

        req.setAttribute("subject", subject);
        req.getRequestDispatcher("subject_update.jsp").forward(req, res);
    }
}