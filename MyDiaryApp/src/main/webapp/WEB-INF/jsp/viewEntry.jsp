<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Diary App view entry page</title>
	<c:url value="/static/css/style.css" var="styleCss"></c:url>
	<link rel="stylesheet" href="${styleCss}">
</head>
<body>
<h1>View entry page</h1>

	<div class="bodypart">
	<div class="body1">
	<img  src="<c:url value="/static/images/diarypic.jpg" />"/>
	</div>
	<div class="body2">
		
				<h1>Entry View</h1>
				<table>
					<tr>
					<td> <label>Date</label></td>
					<td><fmt:formatDate  pattern="dd/MM/yyyy" value="${entry.date}"/><td>
					</tr>
					
					<tr>
					<td> <label>description</label></td> 
						<td>${entry.description}</td>
				
					<tr> <td><input type="hidden" name="userid" value="${user.id}"/></td></tr>
				</table>
				<br><br><br>
				<a href="./userhome"><button type="submit" style="width: 130px;height: 40px"><h3>Back to home</h3></button></a><br><br><br>
	</div>
	</div>
	
</body>
</html>