
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

<style>
body {
	background-color: #e9f7ef;
}

.card {
	border: none;
	border-radius: 12px;
	overflow: hidden;
}

.card-header {
	background-color: #198754;
	padding: 18px;
}

.btn-success {
	background-color: #198754;
}
</style>

</head>

<body>

	<div class="container mt-5">

		<div class="card shadow mx-auto" style="max-width: 600px;">

			<div class="card-header text-white">
				<h3 class="text-center mb-0">Add Employee</h3>
			</div>

			<div class="card-body p-4">

				<c:if test="${not empty error}">
					<div class="alert alert-danger">${error}</div>
				</c:if>

				<form action="EmployeeServlet" method="POST">

					<div class="mb-3">
						<label class="form-label">Name</label> <input type="text"
							name="name" class="form-control"
							placeholder="Enter employee name" required>
					</div>

					<div class="mb-3">
						<label class="form-label">Date of Birth</label> <input type="date"
							name="dob" class="form-control"
							max="<%= java.time.LocalDate.now().minusYears(18) %>" required>
					</div>

					<div class="mb-3">
						<label class="form-label">Position</label> <input type="text"
							name="position" class="form-control"
							placeholder="Enter employee position" required>
					</div>

					<div class="mb-3">
						<label class="form-label">Department</label> <input type="text"
							name="department" class="form-control"
							placeholder="Enter department">
					</div>


					<div class="mb-3">

						<label class="form-label">Department</label> <select
							name="department_id" class="form-select" required>

							<option value="">--- Select Department ---</option>

							<c:forEach var="dept" items="${departments}">
								<option value="${dept.id}">${dept.name}</option>
							</c:forEach>

						</select>

					</div>

					<button type="submit" class="btn btn-success">Add Employee
					</button>

					<a href="${pageContext.request.contextPath}/lsitEmployee"
						class="btn btn-secondary"> Back to Employee List </a>

				</form>

			</div>
		</div>

	</div>

</body>
</html>
