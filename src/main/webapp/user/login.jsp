<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>User Login</h2>

<form action="${pageContext.request.contextPath}/LoginServlet"
method="post">

Email:
<input type="email" name="email" required>
<br><br>

Password:
<input type="password" name="password" required>
<br><br>

<button type="submit">Login</button>

</form>

<p style="color:red">${errorMessage}</p>

<a href="${pageContext.request.contextPath}/RegisterServlet">
Create Account
</a>

</body>
</html>