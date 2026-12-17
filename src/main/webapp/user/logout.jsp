<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>Are you sure you want to logout?</h2>

<a href="${pageContext.request.contextPath}/LogoutServlet">
Yes, Logout
</a>

<br><br>

<a href="${pageContext.request.contextPath}/user/home.jsp">
Cancel
</a>


</body>
</html>