<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Study Material</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">

</head>
<body>

	<jsp:include page="admindashboard.jsp"></jsp:include>

	<div class="container mt-5">

		<h2 class="text-center mb-4">Study Materials</h2>

		<table class="table table-bordered table-striped">
			<thead class="table-dark">
				<tr>
					<th>Sr No.</th>
					<th>Topic Name</th>
					<th>Course Name</th>
					<th>Download</th>
				</tr>
			</thead>

			<tbody>

				<c:forEach var="m" items="${mlist}" varStatus="status">

					<tr>
						<td>${status.count}</td>
						<td>${m.name}</td>
						<td>${m.courseName}</td>
						<td><a
							href="${pageContext.request.contextPath}/upload/download/${m.id}"
							class="btn btn-success btn-sm"> Download </a></td>
					</tr>

				</c:forEach>

			</tbody>

		</table>

	</div>

</body>
</html>