<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Diary App update entry page</title>
	<c:url value="/css/style.css" var="styleCss"></c:url>
	<link rel="stylesheet" href="${styleCss}">
</head>
<body>
<h1>View entry page</h1>

	<div class="bodypart">
	<div class="body1">
	<img  src="<c:url value="/images/diarypic.jpg" />"/>
	</div>
	<div class="body2">
		
				<h1>Update Entry</h1>
				<form action="./processEntryUpdate" method="POST">
				<table>
					<tr>
					<td> <label>Date</label></td>
					<td>
					 <input type="text" name="date"
         value="<fmt:formatDate value='${entry.date}' pattern='yyyy-MM-dd'/>"
         readonly
         style="text-align: center;font-size: 30px;font-weight: bold"/>
					</td></tr>
					
					<tr>
					<td> <label>description</label></td> 
						<td><textarea rows="10" cols="40" name="description" style="padding: 10px">
					${entry.description}
				</textarea></td>
				</tr>
				<tr> <td><input type="hidden" name="userid" value="${user.id}"/></td></tr>
				<tr> <td><input type="hidden" name="id" value="${entry.id}"/></td></tr>
				</table>
				<br><br>
				<button type="submit" style="width: 130px; height: 40px"><h3>Update</h3></button>
				</form>
				<br><br><br>
				 <a href="./userhome" style="font-size: 50px;font-weight: bold;text-align: center;color: black;margin-left: 40px">Back to Home</a>
	</div>
	</div>
	
</body>
</html>