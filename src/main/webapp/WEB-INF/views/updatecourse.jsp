<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<jsp:include page="admindashboard.jsp"></jsp:include>
	<form>
		<input type="text" name="id" value="${cid}"  
			placeholder="Enter Id here"><br>
		<br> <input type="text" name="name" value="${course}"
			placeholder="enter course name here"> <br>
		<br>
		<input type="submit" name="s" value="Update Course">  
	</form>
</body>
</html>