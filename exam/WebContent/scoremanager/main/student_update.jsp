<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:import url="/common/base.jsp">
		<c:param name="title">
		得点管理システム
		</c:param>
		<c:param name="scripts"></c:param>
		<c:param name="content">
		<section class="me-4">
		<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">学生情報変更</h2>
				<form action="StudentUpdate.action" method="post">
				<table class="table table-hover">
					<tr>
						<th>入学年度</th>
						<th></th>
							<td>${student.entYear}</td>
							<td class="text-hover">
							</td>
					</tr>
				</table>
				<!-- 学生番号の入力欄 -->
				<table class="table table-hover">
					<tr>
						<th>学生番号</th>
						<th></th>
						<td>${student.no}</td>
							<td class="text-hover">
							</td>
					</tr>
				</table>

				<!-- 氏名の入力欄 -->
				<div>
					<label class="form-label" for="student-name-input">氏名</label>
					<input type="text" class="form-control col-4" id="student-name-input" name="name" value="${student.name}" required>
				</div>

				<input type="hidden" name="no" value="${student.no}">

				<!-- クラスの選択 -->
				<div>
					<label class="form-label" for="student-class_num-select">クラス</label>
					<select class="form-select col-4" id="student-class_num-select" name="class_num">
						<option value="0">-------</option>
						<c:forEach var="num" items="${class_num_set}">
							<option value="${num}" <c:if test="${num==class_num}">selected</c:if>>${num}</option>
						</c:forEach>
					</select>
				</div>

				<!-- 在学中チェックボックス -->
				<div class="text-start mb-3">
					<label class="form-check-label" for="student-is_attend-check">在学中
						<input class="form-check-input" type="checkbox" id="student-is_attend-check" name="is_attend" value="t"
						<c:if test="${!empty is_attend}">checked</c:if>
						/>
					</label>
				</div>

				<!-- 変更ボタン -->
				<div class="start mt-3">
					<button type="submit" class="btn btn-secondary text-white mt-3" name="end">変更</button>
					<div class="text-start mt-3">
						<a href="StudentList.action">戻る</a>
					</div>
				</div>
			</form>
		</section>
		</c:param>
</c:import>