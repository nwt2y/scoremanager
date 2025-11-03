<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:import url="/common/base.jsp">
    <c:param name="title">
    	得点管理システム
    </c:param>
    <c:param name="scripts"></c:param>

   	<c:param name="content">

    		<section class="me-4">
        	<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">成績管理</h2>
        	<div class='container' style='text-align: left;'>
            	<div class='message-container' style='margin: 20px auto; text-align: center;'>
                	<h5 class="bg-opacity-10 py-2 px-4" style="background-color: #3CB371; width: 103%; margin-left: -12px;">登録が完了しました</h5>
            	</div>
            	<div style='display: inline-block; text-align: left;'>
                	<a href='TestRegist.action' class='button' style='margin-right: 30px;'>戻る</a>
                	<a href='StudentList.action?updated=true' class='button'>学生一覧</a>
            	</div>
        	</div>
     </section>
  </c:param>
</c:import>


