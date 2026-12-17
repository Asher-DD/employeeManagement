
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Department</title>

<link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-success text-white">

            <h3 class="text-center mb-0">Edit Department</h3>

        </div>

        <div class="card-body">

            <form action="${pageContext.request.contextPath}/DepartmentEditServlet"
                  method="POST">

                <input type="hidden"
       name="id"
       value="<c:out value='${dept.id}'/>">

                <div class="mb-3">

                    <label class="form-label">Department Name</label>

                    <input type="text"
                           name="name"
                           class="form-control"
                           value="<c:out value='${dept.name}'/>"
                           placeholder="Enter department name"
                           required>

                </div>

                <div class="mb-3">

                    <label class="form-label">Description</label>

                    <textarea name="description"
                              class="form-control"
                              rows="4"
                              placeholder="Enter department description"
                              required><c:out value="${dept.description}"/></textarea>

                </div>

                <button type="submit" class="btn btn-success">
                    Update Department
                </button>

                <a href="${pageContext.request.contextPath}/DepartmentListServlet"
                   class="btn btn-secondary">
                    Back to Department List
                </a>

            </form>

        </div>

    </div>

</div>

</body>
</html>
