<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Diary App login page</title>
	<c:url value="/css/style.css" var="styleCss"></c:url>
	<link rel="stylesheet" href="${styleCss}">
</head>
<body>
<h1>Login page</h1>

	<div class="bodypart">
	<div class="body1">
	<img  src="<c:url value="/images/diarypic.jpg" />"/>
	</div>
	<div class="body2">
		<form action="./authenticate" method="POST">
				<h1>Please enter the details to login</h1>
				<table>
					<tr>
					<td> <label>username</label></td>
					<td> <input type="text" name="username"/></td>
					</tr>
					
					<tr>
					<td> <label>password</label></td>
					<td> <input type="password" name="password"/></td>
					
				</table>
				<br/><br/><button type="submit" name="button"> LOGIN </button>
		</form>
			<br/><br/>
			<h1>new user? please <a href="./register">REGISTER</a> here</h1>
		
	</div>
	</div>
	
</body>
</html>