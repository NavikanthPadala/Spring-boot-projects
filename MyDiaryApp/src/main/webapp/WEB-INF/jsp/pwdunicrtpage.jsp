<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>incorrect username ans passowrd page</title>
<c:url value="/css/style.css" var="styleCss"></c:url>
	<link rel="stylesheet" href="${styleCss}">
</head>
<body>
	<h1>Incorrect username and password</h1>
	<h1><a href="./login">LOGIN</a></h1> <h1>or</h1> <h1><a href="./register"> REGISTER HERE</a></h1>
</body>
</html>