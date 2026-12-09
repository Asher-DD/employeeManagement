
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>

<link rel="stylesheet"
 href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

</head>
<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-success text-white">
            <h3 class="text-center mb-0">Employee List</h3>
        </div>

        <div class="card-body">

            <div class="d-flex justify-content-between mb-3">
                <h5>Employee Information</h5>

                <a href="addEmployee.jsp"
                   class="btn btn-success">
                   + Add Employee
                </a>
            </div>

            <div class="table-responsive">

                <table class="table table-bordered table-hover text-center align-middle">

                    <thead class="table-success">
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>DOB</th>
                            <th>Position</th>
                            <th>Department</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>

                        <c:forEach var="emp" items="${employees}">

                            <tr>
                                <td>${emp.id}</td>
                                <td>${emp.name}</td>
                                <td>${emp.dob}</td>
                                <td>${emp.position}</td>
                                <td>${emp.department}</td>

                                <td>
                                    <a href="${pageContext.request.contextPath}/EditServlet?id=${emp.id}"
                                       class="btn btn-primary btn-sm">
                                        Edit
                                    </a>

                                    <a href="${pageContext.request.contextPath}/DeleteServlet?id=${emp.id}"
                                       class="btn btn-danger btn-sm"
                                       onclick="return confirm('Are you sure you want to delete this employee?')">
                                        Delete
                                    </a>
                                </td>
                            </tr>

                        </c:forEach>

                        <c:if test="${empty employees}">
                            <tr>
                                <td colspan="6" class="text-muted">
                                    No Employee Records Found!
                                </td>
                            </tr>
                        </c:if>

                    </tbody>

                </table>

            </div>

        </div>
    </div>

</div>

</body>
</html>
