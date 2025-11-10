<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Diary App add entry page</title>
	<c:url value="/css/style.css" var="styleCss"></c:url>
	<link rel="stylesheet" href="${styleCss}">
</head>
<body>
<h1>Add entry page</h1>

	<div class="bodypart">
	<div class="body1">
	<img  src="<c:url value="/images/diarypic.jpg" />"/>
	</div>
	<div class="body2">
		<form action="./insertentry" method="POST">
				<h1>Please add the entry</h1>
				<table>
					<tr>
					<td> <label>Date</label></td>
					<td> <input type="date" name="date"/></td>
					</tr>
					
					<tr>
					<td> <label>description</label></td>
					<td> 
						<textarea rows="10" cols="40" name="description">
						
						</textarea>
					</td>
					<tr> <td><input type="hidden" name="userid" value="${user.id}"/></td></tr>
				</table>
				
				<br/><br/><button type="submit" name="button"> SAVE </button>
		</form>
		
	</div>
	</div>
	
</body>
</html>