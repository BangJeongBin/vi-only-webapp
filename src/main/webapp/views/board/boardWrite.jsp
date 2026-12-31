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

	<form method="post" action="<%= request.getContextPath() %>/board/writeOk">
		<div class="row g-3">
			<div class="col-md-6">
				<label class="form-label small fw-semibold" for="user_id">작성자</label>
                		<input type="text" class="form-control-plaintext" id="user_id" name="user_id" value="<%= userId %>" readonly>
              		</div>

			<div class="col-md-6">
				<label class="form-label small fw-semibold" for="post_regDate">작성일</label>
				<input type="text" class="form-control form-control-hw" id="post_regDate" name="post_regDate" readonly>
			</div>

			<div class="col-12">
				<label class="form-label small fw-semibold" for="post_title">제목</label>
				<input type="text" class="form-control form-control-hw" id="post_title" name="post_title" required>
				<div class="invalid-feedback">제목을 작성하세요.</div>
			</div>

			<div class="col-12">
				<label class="form-label small fw-semibold" for="post_content">Message</label>
				<textarea class="form-control form-control-hw" id="post_content" name="post_content" rows="4"required=""></textarea>
				<div class="invalid-feedback">본문을 작성하세요.</div>
			</div>
			
			<div class="col-12">
				<label class="visually-hidden" for="post_pw">Password</label>
				<div class="input-group">
      					<div class="input-group-text"><i class="bi bi-lock"></div>
      					<input type="text" class="form-control" id="post_pw" name="post_pw" placeholder="Password">
				</div>
				<div class="invalid-feedback">글 비밀번호를 입력하세요.</div>
			</div>

			<br>

			<div class="col-12">
				<button type="submit" class="btn-hw-primary">저장<i class="bi bi-send"></i></button>
			</div>
		</div>
	</form>

</div>

</body>
</html>

