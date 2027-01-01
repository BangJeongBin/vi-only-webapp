<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@page import="java.util.List"%>
<%@page import="com.board.model.PostDTO"%>

<%
	PostDTO content = (PostDTO)request.getAttribute("Content");
%>

<jsp:include page="../../include/header.jsp" />

<div class="container col-md-6">

	<div class="row g-3">
		<div class="col-md-3 offset-md-2">
			<label class="form-label small fw-semibold" for="user_id">작성자</label>
			<input type="text" class="form-control form-control-hw" 
				id="user_id" name="user_id" value="<%= content.getUser_id() %>" readonly>
		</div>
		<div class="col-md-3 offset-md-2">
			<label class="form-label small fw-semibold" for="post_regDate">작성일</label>
			<input type="text" class="form-control form-control-hw" 
				id="post_regDate" name="post_regDate" value="<%= content.getPost_regDate() %>" readonly>
		</div>

		<div class="col-8 offset-md-2">
			<label class="form-label small fw-semibold" for="post_title">제목</label>
			<input type="text" class="form-control form-control-hw" 
				id="post_title" name="post_title" value="<%= content.getPost_title() %>" required>
		</div>

		<div class="col-8 offset-md-2">
			<label class="form-label small fw-semibold" for="post_content">본문</label>
			<textarea class="form-control form-control-hw" id="post_content" name="post_content" 
				rows="10" required><%= content.getPost_content() %></textarea>
		</div>
			
		<br>

		<div class="col-12">
			<button type="submit" class="btn btn-secondary">뒤로가기</button>
		</div>
	</div>

</div>

</body>
</html>

