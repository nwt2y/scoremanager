<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:import url="/common/base.jsp">
    <c:param name="title">
    	得点管理システム
    </c:param>

    <c:param name="scripts"></c:param>

    <c:param name="content">
        <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">学生情報登録</h2>
        <div class='container' style='text-align: left;'>
            <div class='message-container' style='margin: 20px auto; text-align: center;'>
                <h5 class="bg-opacity-10 py-2 px-4" style="background-color: #3CB371; width: 103%; margin-left: -12px;">登録が完了しました</h5>
            </div>
            <div style='display: inline-block; text-align: left;'>
                <a href='StudentCreate.action' class='button' style='margin-right: 30px;'>戻る</a>
                <a href='StudentList.action?updated=true' class='button'>学生一覧</a>
            </div>
        </div>
	</c:param>
</c:import>