package scoremanager;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Teacher;
import dao.TeacherDao;
import tool.Action;

public class LoginExecuteAction extends Action {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
        try {
            // id、パスワードを受け取って確認する
            String id = req.getParameter("id");
            String password = req.getParameter("password");

            TeacherDao dao = new TeacherDao();
            Teacher teacher = dao.login(id, password);

            if (teacher != null) {
                teacher.setAuthenticated(true);
                req.getSession().setAttribute("user", teacher);

                // リダイレクトを使用してメインメニューへ移動
                String url = "main/Menu.action";
                res.sendRedirect(url);
            } else {
            	req.setAttribute("id", id);
                req.setAttribute("error", "IDまたはパスワードが正しくありません。");
                req.getRequestDispatcher("login.jsp").forward(req, res);            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "IDまたはパスワードが正しくありません。"); // 例外発生時も統一
            req.getRequestDispatcher("login.jsp").forward(req, res);
        }
    }
}