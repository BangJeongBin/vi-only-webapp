<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@page import="java.util.List"%>
<%@page import="com.board.model.PostDTO"%>

<%	// 게시글 리스트 호출
	List<PostDTO> list = (List<PostDTO>)request.getAttribute("List");
%>

<jsp:include page="../../include/header.jsp" />

<div class="container col-md-6">

	<!-- 게시판 리스트  -->
	<table class="table table-hover">
		<thead>
			<tr>
				<th scope="col" class="text-center">No.</th>
				<th scope="col" class="text-center">제목</th>
				<th scope="col" class="text-center">작성자</th>
				<th scope="col" class="text-center">작성일</th>
			</tr>
		</thead>
		<tbody>

		<%
			if (list.size() != 0) {
				for (PostDTO post : list) {
		%>			
					<tr>
						<td style="width: 10%" class="text-center">
							<%= post.getPost_num() %></td>
						<td style="width: 50%" class="text-center">
							<a href="<%= request.getContextPath() %>/board/content?num=<%= post.getPost_num() %>">
								<%= post.getPost_title() %></a></td>
						<td style="width: 20%" class="text-center">
							<%= post.getUser_id() %></td>
						<td style="width: 20%" class="text-center">
							<%= post.getPost_regDate().substring(0, 10) %></td>
					</tr>
		<%		}
			} else {
				// 게시물이 없는 경우
		%>		
				<tr>
					<td class="text-center">
						<h3>작성된 게시물이 없습니다.</h3>
					</td>
				</tr>
		<%	} %>

		</tbody>
	</table>


	<!-- 페이지네이션-->
	<p class="text-center">
	<%--
	<%
		for (int i = paging[0]; i <= paging[1]; i++) {
	%>

	<a class="text-reset" href="/boardChat?requestedPage=<%=i%>"><%=i%></a>&nbsp&nbsp

	<%
		}
	%>
	--%>
	</p>


	<!-- 글쓰기 버튼 -->
	<form method="get" action="<%= request.getContextPath() %>/board/write">
		<input type="hidden" name="user_id" value="0">
		<button type="submit" class="btn btn-secondary mb-3">글쓰기</button>
	</form>


</div>

</body>
</html>

