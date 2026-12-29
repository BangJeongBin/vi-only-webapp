<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="ko">
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>VI Only Webapp</title>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-rbsA2VBKQhggwzxH7pPCaAqO46MgnOM80zW1RWuH61DGLwZJEdK2Kadq2F9CUG65" crossorigin="anonymous">
</head>
<body class="text-center">

	<div class="container">
		<header class="d-flex flex-wrap align-items-center justify-content-center justify-content-md-between py-3 mb-4 border-bottom">
			<!-- 네비 버튼 -->
			<ul class="nav col-12 col-md-auto mb-2 justify-content-center mb-md-0">
        			<li><a href="#" class="nav-link px-2 link-secondary">Home</a></li>
			        <li><a href="${pageContext.request.contextPath}/board/list" class="nav-link px-2 link-dark">게시판</a></li>
			        <li><a href="#" class="nav-link px-2 link-dark">Pricing</a></li>
			        <li><a href="#" class="nav-link px-2 link-dark">FAQs</a></li>
			        <li><a href="#" class="nav-link px-2 link-dark">About</a></li>
			</ul>

			<!-- 로그인 버튼 -->
			<div class="col-md-3 text-end">
				<button type="button" class="btn btn-outline-primary me-2">Login</button>
				<button type="button" class="btn btn-primary">Sign-up</button>
			</div>
		</header>
	</div>

	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-kenU1KFdBIe4zVF0s0G1M5b4hcpxyD9F7jL+jjXkk+Q2h455rYXK/7HAuoJl+0I4" crossorigin="anonymous"></script>

