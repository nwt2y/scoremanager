package scoremanager.main;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.School;
import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import tool.Action;

public class StudentCreateExecuteAction extends Action {
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        // セッションから `Teacher` を取得
        Teacher teacher = (Teacher) request.getSession().getAttribute("user");
        if (teacher == null || !teacher.isAuthenticated()) {
            response.sendRedirect("login.jsp");
            return;
        }

        // エラーメッセージの格納用
        Map<String, String> errors = new HashMap<>();

        // フォームデータの取得
        String studentNo = request.getParameter("no");
        String studentName = request.getParameter("name");
        String classNum = request.getParameter("class_num");
        boolean isAttend = Boolean.parseBoolean(request.getParameter("is_attend"));
        Integer entYear = null;

        // 入学年度のバリデーション
        try {
            // 入学年度のバリデーション
            entYear = Integer.parseInt(request.getParameter("ent_year"));
            if (entYear == 0) {
                errors.put("ent_year", "入学年度を選択してください");
            }
        } catch (NumberFormatException e) {
            errors.put("ent_year", "入学年度を選択してください");
        }

        // 学生番号のチェック（未入力 & 重複）
        if (studentNo == null || studentNo.trim().isEmpty()) {
            errors.put("no", "学生番号を入力してください");
        } else if (new StudentDao().get(studentNo) != null) {
            errors.put("no", "学生番号が重複しています");
        }

        // 氏名のチェック（未入力）
        if (studentName == null || studentName.trim().isEmpty()) {
            errors.put("name", "氏名を入力してください");
        }

        // クラス番号のチェック（"0"は未選択）
        if (classNum == null || classNum.equals("0")) {
            errors.put("class_num", "クラスを選択してください");
        }

        // 学生番号の重複チェック
        StudentDao studentDao = new StudentDao();
        if (studentNo != null && !studentNo.trim().isEmpty() && studentDao.get(studentNo) != null) {
            errors.put("no", "学生番号が重複しています");
        }

        // エラーがあればフォームに戻る
        if (!errors.isEmpty()) {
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
            request.setAttribute("errors", errors);
            request.setAttribute("no", studentNo);
            request.setAttribute("name", studentName);
            request.setAttribute("ent_year", entYear);
            request.setAttribute("class_num", classNum);
            request.getRequestDispatcher("student_create.jsp").forward(request, response);
            return;
        }

        // `Student` インスタンスを生成
        School school = teacher.getSchool();
        Student student = new Student();
        student.setNo(studentNo);
        student.setName(studentName);
        student.setEntYear(entYear);
        student.setClassNum(classNum);
        student.setAttend(isAttend);
        student.setSchool(school);

        // `StudentDao` を使用してデータベースに保存
        boolean success = studentDao.save(student);

        // 結果の処理
        if (success) {
            response.sendRedirect("student_create_done.jsp");
        } else {
            errors.put("general", "登録に失敗しました");
            request.setAttribute("errors", errors);
            request.getRequestDispatcher("student_create.jsp").forward(request, response);
        }
    }
}