<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="scripts"></c:param>

    <c:param name="content">
        <section class="me-4">
            <h2 class="h3 mb-3 fw-bold bg-secondary bg-opacity-10 py-2 px-4">学生情報登録</h2>
            <form action="StudentCreateExecute.action" method="post">

            <!-- 入学年度の選択 -->
            <div>
                <label class="form-label" for="student-f1-select">入学年度</label>
                <select class="form-select col-4" id="student-f1-select" name="ent_year">
                    <option value="0">--------</option>
                    <c:forEach var="year" items="${yearList}">
                        <option value="${year}" <c:if test="${year == ent_year}">selected</c:if>>${year}</option>
                    </c:forEach>
                </select>
                <c:if test="${not empty errors.ent_year}">
                    <p class="text-warning">${errors.ent_year}</p>
                </c:if>
            </div>

            <!-- 学生番号の入力 -->
            <div>
                <label class="form-label" for="student-f2-text">学生番号</label>
                <input type="text" class="form-control col-4" name="no" placeholder="学生番号を入力してください" value="${no}" required>
                <c:if test="${not empty errors.no}">
                    <p class="text-warning">${errors.no}</p>
                </c:if>
            </div>

            <!-- 氏名の入力 -->
            <div>
                <label class="form-label" for="student-f3-text">氏名</label>
                <input type="text" class="form-control col-4" name="name" placeholder="氏名を入力してください" value="${name}" required>
                <c:if test="${not empty errors.name}">
                    <p class="text-warning">${errors.name}</p>
                </c:if>
            </div>

            <!-- クラス選択 -->
            <div>
                <label class="form-label" for="student-f2-select">クラス</label>
                <select class="form-select col-4" id="student-f2-select" name="class_num">
                    <option value="0">-------</option>
                    <c:forEach var="num" items="${class_num_set}">
                        <option value="${num}" <c:if test="${num == class_num}">selected</c:if>>${num}</option>
                    </c:forEach>
                </select>
                <c:if test="${not empty errors.class_num}">
                    <p class="text-warning">${errors.class_num}</p> <!-- 赤から黄色に変更 -->
                </c:if>
            </div>

            <!-- 登録ボタン -->
            <button type="submit" class="btn btn-secondary text-white mt-3" name="end">登録して終了</button>

            <!-- 戻るリンク -->
            <div class="text-start mt-3">
                <a href="StudentList.action">戻る</a>
            </div>

            </form>
        </section>
    </c:param>
</c:import>