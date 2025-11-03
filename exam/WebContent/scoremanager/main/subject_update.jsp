<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:import url="/common/base.jsp">
    <c:param name="title">
    	得点管理システム
    </c:param>

    <c:param name="scripts"></c:param>
    <c:param name="content">
        <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">科目情報変更</h2>

        <div class='container'>
            <div class='mb-2 py-2 border-bottom'>
                <strong class='d-block'>科目コード</strong>
                <div class='fs-5'>${subject.cd}</div>
            </div>

            <c:if test='${not empty message}'>
                <div class='alert mb-4'>
                    <span class='text-warning fw-bold'>${message}</span> <!-- 文字のみ黄色 -->
                </div>
            </c:if>

            <form action='SubjectUpdateExecute.action' method='post'>
                <input type='hidden' name='cd' value='${subject.cd}' />

                <div class='py-2 mb-2'>
                    <label class='form-label' for='subject-f1-input'>科目名</label>
                    <input type='text' class='form-control' id='subject-f1-input' name='name'
                           value='${subject.name}' required>
                </div>

                <div class='row mt-3 text-start'>
                    <div class='col-12 mb-2'>
                        <button type='submit' class='btn btn-primary'>変更</button>
                    </div>
                    <div class='col-12'>
                        <a href='SubjectList.action' class='btn btn-link'>戻る</a>
                    </div>
                </div>
            </form>
        </div>
	</c:param>
</c:import>