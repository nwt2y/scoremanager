<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:import url="/common/base.jsp">
<c:param name="title">
    得点管理システム
</c:param>
    <c:param name="content">
    <html>
<head>
    <link rel="stylesheet" href="../css/bootstrap.min.css">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .section-card {
            background-color: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.1);
            margin-top: 30px;
        }
        .section-card label {
            font-weight: bold;
        }
        .search-btn {
            min-width: 80px;
        }
        .search-btn.subject-btn {
            margin-top: 12px; /* 科目情報検索ボタンの高さをさらに下げる */
            margin-left: 45px; /* 科目情報検索ボタンを少し右へ配置 */
            background-color: #6c757d; /* 学生情報の検索ボタンと同じ色に変更 */
            border-color: #6c757d;
        }
        .search-btn.student-btn {
            margin-top: 12px; /* 学生情報検索ボタンの高さを少し下げる */
            margin-left: 10px; /* 学生情報検索ボタンを少し右へ配置 */
        }
        .info-label {
            font-size: 0.9rem;
            font-weight: bold;
            margin-right: 10px;
            position: relative;
            top: -18px; /* 「学生情報」と「科目情報」の文字の位置を少し上げる */
            margin-left: -17px; /* 「学生情報」と「科目情報」の文字を少し左へ移動 */
        }
        .subject-label {
            position: relative;
            top: -18px; /* 「科目情報」の文字をさらに少し上げる */
        }
        .note-text {
            color: #007bff;
            margin-top: 15px;
        }
        hr {
            border: none;
            height: 2px;
            background-color: #ccc;
            margin: 20px 0;
        }
    </style>
</head>
        <!-- 検索フォーム -->
        <h3 class="mb-4">
            <c:choose>
            	<c:when test="${not empty subjectList}">成績一覧(科目)</c:when>
            	<c:when test="${not empty studentList}">成績一覧(学生)</c:when>
                <c:otherwise>検索結果</c:otherwise>
            </c:choose>
        </h3>
        <div class="section-card">

            <!-- 科目情報検索フォーム -->
            <form action="TestListSubjectExecute.action" method="post" class="row align-items-end mb-4">
                <div class="col-md-3">
                    <label for="entYear">入学年度</label>
                    <select class="form-select" name="entYear" id="entYear">
                        <option value="">------</option>
                        <c:forEach var="year" begin="2014" end="2025">
                            <option value="${year}" <c:if test="${year == entYear}">selected</c:if>>${year}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="col-md-3">
                    <label for="classNum">クラス</label>
                    <select class="form-select" name="classNum" id="classNum">
                        <option value="">------</option>
                        <c:forEach var="cls" items="${classes}">
                            <option value="${cls}" <c:if test="${cls == classNum}">selected</c:if>>${cls}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="col-md-3">
                    <label for="subject">科目</label>
                    <select class="form-select" name="subject" id="subject">
                        <option value="">------</option>
                        <c:forEach var="subj" items="${subjects}">
                            <option value="${subj.name}" <c:if test="${subj.name == subject}">selected</c:if>>${subj.name}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="col-md-3 text-end">
                    <button type="submit" class="btn btn-secondary search-btn">検索</button>
                </div>
            </form>
<hr>
            <!-- 学生情報検索フォーム -->
            <form action="TestListStudentExecute.action" method="post" class="row align-items-end">
                <div class="col-md-9">
                    <label for="studentNo">学生番号</label>
                    <input type="text" class="form-control" name="studentNo" id="studentNo"
                           placeholder="学生番号を入力してください" value="${studentNo}">
                </div>
                <div class="col-md-3 text-end">
                    <button type="submit" class="btn btn-secondary search-btn">検索</button>
                </div>
            </form>

            <!-- メッセージ -->
            <c:if test="${not empty errorMessage}">
                <p class="mt-3">${errorMessage}</p>
            </c:if>
        </div>

        <!-- 科目成績表示 -->
        <c:if test="${not empty studentList}">
            <div class="section-card">
                <p>氏名: ${targetStudent.name} (${targetStudent.no})</p>
                <table class="table table-bordered">
                    <thead>
                        <tr>
                            <th>科目名</th>
                            <th>科目コード</th>
                            <th>回数</th>
                            <th>点数</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="record" items="${studentList}">
                            <tr>
                                <td>${record.subjectName}</td>
                                <td>${record.subjectCd}</td>
                                <td>${record.num}</td>
                                <td>${record.point}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>

        <!-- 科目別成績表示 -->
        <c:if test="${not empty subjectList}">
            <div class="section-card">
                <p>科目: ${subject}</p>
                <table class="table table-bordered">
                    <thead>
                        <tr>
                            <th>入学年度</th>
                            <th>クラス</th>
                            <th>学生番号</th>
                            <th>氏名</th>
                            <th>1回</th>
                            <th>2回</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="record" items="${subjectList}">
                            <tr>
                                <td>${record.entYear}</td>
                                <td>${record.classNum}</td>
                                <td>${record.studentNo}</td>
                                <td>${record.studentName}</td>
                                <td>${record.getPoint(1)}</td>
                                <td>${record.getPoint(2)}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>
    </c:param>
</c:import>