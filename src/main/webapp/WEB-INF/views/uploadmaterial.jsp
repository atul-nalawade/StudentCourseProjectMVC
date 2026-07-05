<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<%@ taglib uri ="jakarta.tags.core" prefix="c"%>

</head>
<body>

	<jsp:include page="admindashboard.jsp"></jsp:include>
	<br>
	<br>

	<form action="${pageContext.request.contextPath}/upload/savematerial" method="post" enctype="multipart/form-data">
	<div class="container p-5 m-2">
		<div class="form_group p-2 m-2">
			<input type="text" name="name" value="" class="form-control" placeholder="Enter topic name"/>
		</div>

		<div class="form_group p-2 m-2">
			<input type="file" name="material" value=""  class="form-control" />
		</div>
		
		<div class="form_group p-2 m-2">
    	<select name="course" class="form-control">
        	<c:forEach var="course" items="${clist}">
            	<option value="${course.getCid()}">${course.getCourse()}</option>
        	</c:forEach>
    	</select>
		</div>
		
		<div class="form_group p-2 m-2">
			<input type="submit" name="s" value="Upload Material"
				 class="form-control" />
		</div>
	</div>
</form>
<h1>${msg}</h1>
</body>
</html>