<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<form action="${pageContext.request.contextPath}/EditServlet" method="POST">
 <input type="hidden" name="id" value= "<c:out value='${emp.id }'/>" required>
Name: <input type="text" name="name" value= "<c:out value='${emp.id }'/>" required> <br>
Date of Birth: <input type="date" name="dob"  max="<%= java.time.LocalDate.now().minusYears(18) %>"
value= "<c:out value='${emp.id }'/>"
        required> <br>
Position: <input type="text" name="position" value= "<c:out value='${emp.id }'/>" required> <br>
Department: <input type="text" name="department" value= "<c:out value='${emp.id }'/>" required> <br>
<input type="submit" value="Update">




</form>

</body>
</html>