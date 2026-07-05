<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Courses</title>

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<!-- Bootstrap Icons -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">

</head>
<body class="bg-light">

<jsp:include page="admindashboard.jsp"></jsp:include>

<div class="container mt-5">

    <h2 class="text-center mb-4">Course List</h2>
    
    <div>
    <input type ="text" name ="name" value =""/>
    
    </div>

    <div class="card shadow">
        <div class="card-body">

            <table class="table table-striped table-hover table-bordered text-center">

                <thead class="table-dark">
                    <tr>
                        <th>Course ID</th>
                        <th>Course Name</th>
                        <th>Actions</th>
                    </tr>
                </thead>

                <tbody>
                    <c:forEach var="course" items="${clist}">
                        <tr>
                            <td>${course.cid}</td>
                            <td>${course.course}</td>

                            <td>
                                <!-- Update Button -->
                                <a href="${pageContext.request.contextPath}/course/updcourse?cid=${course.cid}&name=${course.course}" 
                                   class="btn btn-warning btn-sm">
                                    <i class="bi bi-pencil-square"></i>
                                </a>

                                <!-- Delete Button -->
                                
                                
                                <a href="${pageContext.request.contextPath}/course/delcourse?cid=${course.cid}" 
                                   class="btn btn-danger btn-sm"
                                   onclick="return confirm('Are you sure you want to delete this course?')">
                                    <i class="bi bi-trash"></i>
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>

            </table>
        </div>
    </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>