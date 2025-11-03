<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:import url="/common/base.jsp">
<c:param name="title">
    得点管理システム
</c:param>
<c:param name="content">
<html>
<head>
    <title>成績参照</title>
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
<body class="container">
    <section class="me-4">
        <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">成績参照</h2>
        <div class="section-card">

            <!-- 科目情報検索フォーム -->
            <div class="row align-items-end mb-4">
                <label class="info-label subject-label col-md-2 text-end">科目情報</label>
                <form action="TestListSubjectExecute.action" method="post" class="col-md-8 row">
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
                    <div class="col-md-5">
                        <label for="subject">科目</label>
                        <select class="form-select" name="subject" id="subject">
                            <option value="">------</option>
                            <c:forEach var="subj" items="${subjects}">
                                <option value="${subj.name}" <c:if test="${subj.name == subject.name}">selected</c:if>>${subj.name}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-md-1 text-end">
                        <button type="submit" class="btn btn-secondary search-btn subject-btn">検索</button>
                    </div>
                    <c:if test="${not empty errorMessageSubject}">
    					<div class="text-danger mt-2">${errorMessageSubject}</div>
					</c:if>
                </form>
            </div>

            <hr>

            <!-- 学生情報検索フォーム -->
            <div class="row align-items-end">
    			<label class="info-label col-md-2 text-end">学生情報</label>
    			<form action="TestListStudentExecute.action" method="post" class="col-md-10 row">
        	<div class="col-md-5">
            <label for="studentNo">学生番号</label>
            <input type="text" class="form-control" name="studentNo" id="studentNo"
                   placeholder="学生番号を入力してください" value="${studentNo}" required>
            <!-- メッセージの表示部分はブラウザに依存 -->
        	</div>
        	<div class="col-md-3 text-end">
            	<button type="submit" class="btn btn-secondary search-btn student-btn">検索</button>
        	</div>
        	<c:if test="${not empty errorMessageStudent}">
    			<div class="alert alert-warning mt-3">${errorMessageStudent}</div>
			</c:if>

    	</form>
		</div>
            <!-- メッセージ -->
            <c:if test="${empty studentList && empty subjectList}">
                <div class="note-text">
                    科目情報を選択または学生情報を入力して検索ボタンをクリックしてください
                </div>
            </c:if>
        </div>
    </section>
</body>
</c:param>
</c:import>
</html>