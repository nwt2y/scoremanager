package scoremanager.main;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.Teacher;
import dao.ClassNumDao;
import tool.Action;

public class StudentCreateAction extends Action {
    @Override
	public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        // セッションから `Teacher` を取得
        Teacher teacher = (Teacher) request.getSession().getAttribute("user");
        if (teacher == null || !teacher.isAuthenticated()) {
            response.sendRedirect("login.jsp");
            return;
        }

        // 教師の所属する学校のクラス情報を取得
        List<String> classNums = new ClassNumDao().filter(teacher.getSchool());
        request.setAttribute("class_num_set", classNums);

        // 10年前から10年後までの年リストを生成
        List<Integer> yearList = new ArrayList<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = currentYear - 10; i <= currentYear + 10; i++) {
            yearList.add(i);
        }
        request.setAttribute("yearList", yearList);

        // 入力フォームページへ遷移
        request.getRequestDispatcher("student_create.jsp").forward(request, response);
    }
}