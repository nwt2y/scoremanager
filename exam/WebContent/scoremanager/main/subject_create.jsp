<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:import url="/common/base.jsp">
    <c:param name="title">科目情報登録</c:param>
    <c:param name="scripts"></c:param>

    <c:param name="content">
        <section class="me-4">
            <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">科目情報登録</h2>
            <form action="SubjectCreateExecute.action" method="post">

				<c:if test="${not empty isduplicate}">
    <div style="color: #FFD700; font-weight: bold; margin-top: 10px;">${isduplicate}</div> <!-- より見やすい黄色 -->
</c:if>

                <div>
                    <label class="form-label" for="subject-cd">科目コード</label>
                    <input type="text"  class="form-control col-4" id="subject-cd" name="cd" placeholder="科目コードを入力してください" required>
                </div>

                <div>
                    <label class="form-label" for="subject-name">科目名</label>
                    <input type="text" class="form-control col-4" id="subject-name" name="name" placeholder="科目名を入力してください" required>
                </div>

				<div class="start mt-3">
					<button type="submit" class="btn btn-primary" name="end">登録</button>
					<div class="text-start mt-3">
							<a href="SubjectList.action">戻る</a>
					</div>
				</div>
            </form>
        </section>
    </c:param>
</c:import>
