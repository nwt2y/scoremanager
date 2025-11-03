<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:import url="/common/base.jsp">
    <c:param name="title">
    	得点管理システム
    </c:param>

    <c:param name="spripts"></c:param>

    <c:param name="content">
        <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">学生情報削除</h2>
        <div class='container'>
            <div class='message-container' style='text-align: center; margin: 20px auto;'>
                <h5 class="bg-opacity-10 py-2 px-4" style="background-color: #3CB371; width: 103%; margin-left: -12px;">削除が完了しました</h5>
            </div>
            <a href='StudentList.action?updated=true' class='button'>学生管理</a>
        </div>
	</c:param>
</c:import>