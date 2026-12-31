<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@page import="java.util.List"%>
<%@page import="com.board.model.PostDTO"%>
<%--
<%
	String userId = request.getAttribute("userId");
%>
--%>
<jsp:include page="../../include/header.jsp" />

<div class="container col-md-6">

	<form method="post" action="<%= request.getContextPath() %>/board/writeOk" class="needs-validation" novalidate>
		<div class="row g-3">
			<div class="col-md-3 offset-md-2">
				<label class="form-label small fw-semibold" for="user_id">작성자</label>
				<%--  <input type="text" class="form-control form-control-hw" id="user_id" name="user_id" value="<%= userId %>" readonly> --%>
				<input type="text" class="form-control form-control-hw" id="user_id" name="user_id" value="userId" readonly>
              		</div>

			<div class="col-md-3 offset-md-2">
				<label class="form-label small fw-semibold" for="post_regDate">작성일</label>
				<input type="text" class="form-control form-control-hw" id="post_regDate" name="post_regDate" readonly>
			</div>

			<div class="col-8 offset-md-2">
				<label class="form-label small fw-semibold" for="post_title">제목</label>
				<input type="text" class="form-control form-control-hw" id="post_title" name="post_title" required>
				<div class="invalid-feedback">제목을 작성하세요.</div>
			</div>

			<div class="col-8 offset-md-2">
				<label class="form-label small fw-semibold" for="post_content">본문</label>
				<textarea class="form-control form-control-hw" id="post_content" name="post_content" rows="10" required></textarea>
				<div class="invalid-feedback">본문을 작성하세요.</div>
			</div>
			
			<div class="col-2 offset-md-2">
				<label class="visually-hidden" for="post_pw">Password</label>
				<div class="input-group has-validation">
					<span class="input-group-text" id="basic-addon1">
						<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-lock" viewBox="0 0 16 16">
							<path fill-rule="evenodd" d="M8 0a4 4 0 0 1 4 4v2.05a2.5 2.5 0 0 1 2 2.45v5a2.5 2.5 0 0 1-2.5 2.5h-7A2.5 2.5 0 0 1 2 13.5v-5a2.5 2.5 0 0 1 2-2.45V4a4 4 0 0 1 4-4M4.5 7A1.5 1.5 0 0 0 3 8.5v5A1.5 1.5 0 0 0 4.5 15h7a1.5 1.5 0 0 0 1.5-1.5v-5A1.5 1.5 0 0 0 11.5 7zM8 1a3 3 0 0 0-3 3v2h6V4a3 3 0 0 0-3-3"></path>
						</svg>
					</span>
					<input type="password" class="form-control" id="post_pw" name="post_pw" placeholder="Password" required>
					<div class="invalid-feedback">글 비밀번호를 입력하세요.</div>
				</div>
			</div>

			<br>

			<div class="col-12">
				<button type="submit" class="btn btn-primary">
					<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-lock" viewBox="0 0 16 16">
						<path fill-rule="evenodd" d="M8 0a4 4 0 0 1 4 4v2.05a2.5 2.5 0 0 1 2 2.45v5a2.5 2.5 0 0 1-2.5 2.5h-7A2.5 2.5 0 0 1 2 13.5v-5a2.5 2.5 0 0 1 2-2.45V4a4 4 0 0 1 4-4M4.5 7A1.5 1.5 0 0 0 3 8.5v5A1.5 1.5 0 0 0 4.5 15h7a1.5 1.5 0 0 0 1.5-1.5v-5A1.5 1.5 0 0 0 11.5 7zM8 1a3 3 0 0 0-3 3v2h6V4a3 3 0 0 0-3-3"></path>
					</svg>
					저장
				</button>
			</div>
		</div>
	</form>

</div>

<script>
	// Bootstrap 유효성 검사
	(function () {
		'use strict';

		var forms = document.querySelectorAll('.needs-validation');

		Array.prototype.slice.call(forms).forEach(function (form) {
			form.addEventListener('submit', function (event) {

				// 입력값이 유효하지 않은 경우
				if (!form.checkValidity()) {
					event.preventDefault();
					event.stopPropagation();
				}

				form.classList.add('was-validated');
			}, false);
		});
	})();
</script>

</body>
</html>

