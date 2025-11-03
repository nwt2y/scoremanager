<%-- ログインJSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:import url="/common/base.jsp">

	<c:param name="title">
		得点管理システム
	</c:param>

	<c:param name="scripts">
		<style>
			#login, #password-input {
				width: 100%;
				max-width: 400px;
				display: block;
				margin: 0 auto;
				padding: 0.5rem;
				border-radius: 5px;
			}

			.login button {
				width: 100%;
				max-width: 150px;
				display: block;
				margin: 0 auto;
			}
		</style>

		<script type="text/javascript">
			$(function() {
				$('#password-display').change(function() {
					if ($(this).prop('checked')) {
						$('#password-input').attr('type', 'text');
					} else {
						$('#password-input').attr('type', 'password');
					}
				});
			});
		</script>
	</c:param>

	<c:param name="content">
		<section class="w-75 text-center m-auto border pb-3">
			<h2 class="h3 mb-3 fw-normal bg-secondary bg-opacity-10 py-2 px-4">ログイン</h2>
			<form action="LoginExecute.action" method="post">
				<c:if test="${not empty id}">
				<p>ID<input type="text" id="login" name="id" class="form-control" value="${id}" style="ime-mode:disabled;" required></p>
				</c:if>
				<c:if test="${empty id}">
				<p>ID<input type="text" id="login" name="id" class="form-control" placeholder="半角でご入力ください" style="ime-mode: disabled;" required></p>
				</c:if>
				<p>パスワード<input type="password" id="password-input" name="password" class="form-control" placeholder="30文字以内の半角英数でご入力ください" style="ime-mode: disabled;" required></p>
				<p><input type="checkbox" id="password-display" name="chk_d_ps" class="form-check-input">
				<label for="password-display" class="form-check-label">パスワードを表示</label></p>
				<div class="login">
					<button type="submit" class="btn btn-primary">ログイン</button>
					<c:if test="${not empty error}">
						<div style="color: red; margin-top: 10px;">${error}</div>
					</c:if>
				</div>
			</form>
		</section>
	</c:param>
</c:import>