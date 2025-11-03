package scoremanager.main;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.School;
import bean.Student;
import bean.Subject;
import bean.Teacher;
import bean.Test;
import dao.ClassNumDao;
import dao.SchoolDao;
import dao.StudentDao;
import dao.SubjectDao;
import dao.TestDao;
import tool.Action;

public class TestRegistExecuteAction extends Action {
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String action = request.getParameter("action");
        System.out.println("Action: " + action);

        try {
            Teacher teacher = (Teacher) request.getSession().getAttribute("user");
            if (teacher == null || teacher.getSchool() == null) {
                System.out.println("Teacher is null or School is null");
                response.sendRedirect("login.jsp");
                return;
            }
            School school = teacher.getSchool();
            System.out.println("Teacher: " + teacher.getName());
            System.out.println("School: " + school.getName());

            if ("search".equals(action)) {
                try {
                    String schoolCd = request.getParameter("schoolCd");
                    String classNum = request.getParameter("classNum");
                    String subjectCd = request.getParameter("subjectCd");
                    String timesStr = request.getParameter("times");
                    String entYearStr = request.getParameter("entYear");

                    System.out.println("=== 検索パラメータ ===");
                    System.out.println("schoolCd: " + schoolCd);
                    System.out.println("classNum: " + classNum);
                    System.out.println("subjectCd: " + subjectCd);
                    System.out.println("timesStr: " + timesStr);
                    System.out.println("entYearStr: " + entYearStr);
                    System.out.println("====================");

                    if (schoolCd == null || schoolCd.isEmpty() || schoolCd.equals("全て") ||
                        classNum == null || classNum.isEmpty() || classNum.equals("全て") ||
                        subjectCd == null || subjectCd.isEmpty() || subjectCd.equals("全て") ||
                        timesStr == null || timesStr.isEmpty() || timesStr.equals("全て") ||
                        entYearStr == null || entYearStr.isEmpty() || entYearStr.equals("全て")) {

                        System.out.println("入力チェック未通過");

                        request.setAttribute("error", "入学年度とクラスと科目と回数を選択してください。");

                        ClassNumDao classDao = new ClassNumDao();
                        List<String> classList = classDao.filter(school);
                        request.setAttribute("class_list", classList);

                        SubjectDao subjectDao = new SubjectDao();
                        List<Subject> subjectList = subjectDao.filter(school);
                        request.setAttribute("subject_list", subjectList);

                        request.setAttribute("schoolCd", school.getCd());

                        request.getRequestDispatcher("test_regist.jsp").forward(request, response);
                        return;
                    }

                    int no = Integer.parseInt(timesStr);
                    int entYear = Integer.parseInt(entYearStr);

                    Subject subject = new Subject();
                    subject.setCd(subjectCd);

                    TestDao dao = new TestDao();
                    List<Test> testList = dao.filter(entYear, classNum, subject, no, school);

                    ClassNumDao classDao = new ClassNumDao();
                    List<String> classList = classDao.filter(school);

                    SubjectDao subjectDao = new SubjectDao();
                    List<Subject> subjectList = subjectDao.filter(school);

                    request.setAttribute("class_list", classList);
                    request.setAttribute("subject_list", subjectList);
                    request.setAttribute("test_list", testList);

                    request.setAttribute("schoolCd", school.getCd());
                    request.setAttribute("classNum", classNum);
                    request.setAttribute("subjectCd", subjectCd);
                    request.setAttribute("times", no);
                    request.setAttribute("entYear", entYear);

                    request.getRequestDispatcher("test_regist.jsp").forward(request, response);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return;
            }

            if ("update".equals(action)) {
                Map<String, String[]> paramMap = request.getParameterMap();
                List<Test> list = new ArrayList<>();
                StudentDao studentDao = new StudentDao();
                SchoolDao schoolDao = new SchoolDao();

                for (String key : paramMap.keySet()) {
                    if (!key.startsWith("score_")) continue;

                    String studentNo = key.substring(6);
                    String rawValue = paramMap.get(key)[0];

                    try {
                        String cleaned = rawValue.replaceAll("[\\s　]", "");
                        cleaned = Normalizer.normalize(cleaned, Normalizer.Form.NFKC);
                        cleaned = cleaned.replaceAll("[\\s\\p{Cntrl}]", "");
                        if (cleaned.isEmpty()) {
                            System.out.println("点数が空です（スキップ）: " + rawValue);
                            continue;
                        }

                        int point = Integer.parseInt(cleaned);

                        // Nullチェック付きの取得
                        Student student = studentDao.get(studentNo);
                        if (student == null) {
                            System.err.println("Student not found: no=" + studentNo);
                            continue;
                        }

                        String schoolCd = request.getParameter("schoolCd");
                        School schoolFromForm = schoolDao.get(schoolCd);
                        if (schoolFromForm == null) {
                            System.err.println("School not found: cd=" + schoolCd);
                            continue;
                        }

                        Test test = new Test();
                        test.setStudent(student);
                        test.setClassNum(request.getParameter("classNum"));
                        test.setSchool(schoolFromForm);
                        test.setNo(Integer.parseInt(request.getParameter("times")));
                        test.setPoint(point);

                        Subject subject = new Subject();
                        subject.setCd(request.getParameter("subjectCd"));
                        test.setSubject(subject);

                        list.add(test);
                    } catch (NumberFormatException e) {
                        System.out.print("rawValue=[" + rawValue + "] → Unicode: ");
                        for (char c : rawValue.toCharArray()) {
                            System.out.print(String.format("\\u%04x", (int) c));
                        }
                        System.out.println();
                    }
                }

                TestDao dao = new TestDao();
                boolean success = dao.save(list);

                if (success) {
                    System.out.println("Test registration successful");
                    request.getRequestDispatcher("test_regist_done.jsp").forward(request, response);
                } else {
                    System.out.println("Test registration failed");
                    request.getRequestDispatcher("test_regist.jsp").forward(request, response);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}