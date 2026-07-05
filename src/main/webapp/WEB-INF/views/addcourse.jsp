<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Course</title>
</head>
<body>

    <jsp:include page="admindashboard.jsp"></jsp:include>

    <h2>Add New Course</h2>

    <form action="${pageContext.request.contextPath}/course/save" method="POST">

        <label>Course Name:</label>
        <input type="text" name="course" required />
        <br><br>

        <input type="submit" value="Add New Course" />
        <input type="reset" value="Clear" />

    </form>
    <br>
    <div>
        <b>${msg}</b>
    </div>
</body>
</html>