<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>VI Only Webapp</title>
</head>
<body>
	<jsp:include page="./include/header.jsp" />

    <h1>VI Only Webapp</h1>

    <h2>JSP 실행 성공!</h2>

    <p>현재 서버 시간:
        <%= java.time.LocalDateTime.now() %>
    </p>

    <p>Welcome to Ubuntu Server.</p>

</body>
</html>
