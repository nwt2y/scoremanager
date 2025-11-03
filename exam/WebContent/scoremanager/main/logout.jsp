<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:import url="/common/base.jsp">
	<c:param  name="title">
		得点管理システム
	</c:param>

	<c:param name="scripts"></c:param>

	<c:param name="content">
		<section class="me-4">
			<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">ログアウト</h2>
				<div class='container'style='text-align: left;'>
        	<div class='message-container' style='margin: 20px auto; text-align: center;'>
            	<h5 class="bg-opacity-10 py-2 px-4" style="background-color: #3CB371; width: 103.5%; margin-left: -12px;">ログアウトしました</h5>
            </div>
            <div style='display: inline-block; text-align: left;'>
            	<a href="../login.jsp">ログイン</a>
       	</div>
      </div>
    </section>
  </c:param>
</c:import>
