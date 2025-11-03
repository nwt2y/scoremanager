<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="scripts"></c:param>
    <c:param name="content">
        <!-- ✅ メイン削除画面 -->
        <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">学生情報削除</h2>

        <!-- ✅ 削除確認メッセージ -->
        <p>「${student.name} (${student.no})」 を削除してもよろしいですか？</p>

        <!-- ✅ 削除フォーム -->
        <form action="StudentDeleteExecute.action" method="post">
            <input type="hidden" name="no" value="${student.no}" />

            <div class="text-start mt-3">
                <button type="submit" class="btn btn-danger">削除</button>
            </div>

            <!-- ✅ 削除ボタンの下に戻るボタンを左揃えで配置 -->
            <div class="text-start mt-5">
                <a href="StudentList.action">戻る</a>
            </div>
        </form>
    </c:param>
</c:import>