<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="ko">
<head>
	<meta charset="UTF-8">
	<title>VI Only Webapp</title>
</head>
<body class="text-center">
	<jsp:include page="../../include/header.jsp" />

	<div class="container col-md-3">
	<main class="form-signin w-100 m-auto">
		<form action="${pageContext.request.contextPath}/login" method="post">>
			<h1 class="h3 mb-3 fw-normal">Please sign in</h1>
			<div class="form-floating">
				<input type="text" class="form-control" id="user_id" name="user_id" placeholder="name@example.com" required>
				<label for="user_id">Email address</label>
			</div>
			<div class="form-floating">
				<input type="password" class="form-control" id="user_pw" name="user_pw" placeholder="Password" required>
				<label for="user_pw">Password</label>
			</div>
		<!-- TODO
			<div class="checkbox mb-3">
				<label><input type="checkbox" value="remember-me"> Remember me</label>
			</div>
		-->
			<button class="w-100 btn btn-lg btn-primary" type="submit">Login</button>
		</form>
		<!-- 에러 메시지 -->
		<p>${errorMessage}</p>
	</main>
	</div>

</body>
</html>
