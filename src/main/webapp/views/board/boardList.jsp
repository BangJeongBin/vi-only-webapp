<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<jsp:include page="../../include/header.jsp" />

<div class="container col-md-6">

	<!-- 게시판 리스트  -->
	<table class="table table-hover">
		<thead>
			<tr>
				<th scope="col" class="text-center">제목</th>
				<th scope="col" class="text-center">글쓴이</th>
				<th scope="col" class="text-center">작성일</th>
				<th scope="col" class="text-center">조회수</th>
			</tr>
		</thead>
		<tbody>
			<tr>
				<td style="width: 60%">
					<a class="text-reset" href="#">게시글 제목</a>
				</td>
				<td style="width: 10%" class="text-center">리스트</td>
				<td style="width: 20%" class="text-center">리스트</td>
				<td style="width: 10%" class="text-center">리스트</td>
			</tr>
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
	<form action="#" method="post">
		<input type="hidden" name="user_id" value="0">
		<button type="submit" class="btn btn-secondary mb-3">글쓰기</button>
	</form>


</div>

</body>
</html>

