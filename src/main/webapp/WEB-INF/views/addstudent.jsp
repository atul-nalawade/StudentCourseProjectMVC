<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<meta charset="UTF-8">
<title>Add Student</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background: #f5f7fa;
}

.card {
	border-radius: 15px;
	box-shadow: 0 5px 20px rgba(0, 0, 0, 0.15);
}

h2 {
	font-weight: bold;
	color: #0d6efd;
}

.btn {
	width: 100%;
}
</style>

</head>
<body>

	<div class="container mt-5">

		<div class="row justify-content-center">

			<div class="col-md-6">

				<div class="card">

					<div class="card-body">

						<h2 class="text-center mb-4">Add New Student</h2>

						<form action="save" method="post">

							<div class="mb-3">
								<label class="form-label">Student Name</label> <input
									type="text" class="form-control" name="sname"
									placeholder="Enter Student Name" required>
							</div>

							<div class="mb-3">
								<label class="form-label">Email</label> <input type="email"
									class="form-control" name="semail" placeholder="Enter Email"
									required>
							</div>

							<div class="mb-3">
								<label class="form-label">Contact Number</label><input
									type="text" class="form-control" name="sconatct"
									placeholder="Enter Contact Number" required>
							</div>

							<div class="mb-3">
								<label class="form-label">Select Course</label> <select
									class="form-select" name="cid" required>

									<option value="">-- Select Course --</option>

									<c:forEach var="cour" items="${courseList}">
										<option value="${cour.cid}">${cour.course}</option>
									</c:forEach>

								</select>
							</div>

							<button type="submit" class="btn btn-primary">Add
								Student</button>

						</form>

						<%
						String msg = (String) request.getAttribute("msg");
						if (msg != null) {
						%>

						<div class="alert alert-success mt-3 text-center">
							<%=msg%>
						</div>

						<%
						}
						%>

					</div>

				</div>

			</div>

		</div>

	</div>

</body>
</html>