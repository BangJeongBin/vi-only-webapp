<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@page import="java.util.List"%>
<%@page import="com.board.model.PostDTO"%>

<%	// 게시글 리스트 호출
	List<PostDTO> list = (List<PostDTO>)request.getAttribute("List");
%>

<jsp:include page="../../include/header.jsp" />

<div class="container col-md-6">

	<form method="post" action="<%= request.getContextPath() %>/board/writeOk">
		<div class="row g-3">
			<div class="col-md-6">
				<label class="form-label small fw-semibold" for="cf-name">작성자</label>
                		<input type="text" class="form-control form-control-hw" id="cf-name" name="user_id" placeholder="Jane Doe" required="">
              		</div>

			<div class="col-md-6">
				<label class="form-label small fw-semibold" for="cf-email">작성일</label>
				<input type="email" class="form-control form-control-hw" id="cf-email" name="post_regDate" placeholder="jane@example.com" required="">
			</div>

			<div class="col-12">
				<label class="form-label small fw-semibold" for="cf-subject">제목</label>
				<input type="text" class="form-control form-control-hw" id="cf-subject" name="post_title" placeholder="How can we help?">
			</div>

			<div class="col-12">
				<label class="form-label small fw-semibold" for="cf-message">Message</label>
				<textarea class="form-control form-control-hw" id="cf-message" name="post_content" rows="4" placeholder="Tell us more…" required=""></textarea>
			</div>
			
			<div class="col-12">
				<label class="visually-hidden" for="autoSizingInputGroup">Username</label>
				<div class="input-group">
      					<div class="input-group-text"><i class="bi bi-lock"></div>
      					<input type="text" class="form-control" id="autoSizingInputGroup" name="post_pw" placeholder="Password">
				</div>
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

