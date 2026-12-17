
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Department List</title>

<link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-success text-white">

            <h3 class="text-center mb-0">Department List</h3>

        </div>

        <div class="card-body">

            <div class="d-flex justify-content-between mb-3">

                <h5>Department Information</h5>

                <a href="${pageContext.request.contextPath}/department/addDepartment.jsp"
                   class="btn btn-success">

                    + Add Department

                </a>

            </div>

            <div class="table-responsive">

                <table class="table table-bordered table-hover text-center align-middle">

                    <thead class="table-success">

                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Description</th>
                            <th>Action</th>
                        </tr>

                    </thead>

                    <tbody>

                        <c:forEach var="dept" items="${deptList}">

                            <tr>

                                <td>${dept.id}</td>

                                <td>${dept.name}</td>

                                <td>${dept.description}</td>

                                <td>

                                    <a href="${pageContext.request.contextPath}/DepartmentEditServlet?id=${dept.id}"
                                       class="btn btn-primary btn-sm">

                                        Edit

                                    </a>

                                    <a href="${pageContext.request.contextPath}/DepartmentDeleteServlet?id=${dept.id}"
                                       class="btn btn-danger btn-sm"
                                       onclick="return confirm('Are you sure you want to delete this department?')">

                                        Delete

                                    </a>

                                </td>

                            </tr>

                        </c:forEach>

                        <c:if test="${empty deptList}">

                            <tr>

                                <td colspan="4" class="text-muted">

                                    No Department Records Found!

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
