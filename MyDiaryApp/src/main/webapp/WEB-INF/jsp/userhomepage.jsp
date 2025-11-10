<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>user home page</title>
<style type="text/css">
	td,th{
	padding: 10px;
	}
</style>
</head>
<body>
	<h1>Welcome ${user.username}</h1>
	
	<h1 style="float: right;color: red;"><a href="./signout">Signout</a></h1>
	
	<h1>List of user: ${user.username} past entries</h1><br><br>
	
	<h2 style="float: right;color: red;"><a href="./saveentry"><button type="submit" style="width:100px;height:60px">Add Entry</button></a></h2>
	
	<br><br><br><br>
	<table border="1" style="height:300px;width: 800px">
		<tr>
			<th>Date</th>
			<th colspan="3">Actions</th>
		</tr>
		<c:if test="${entrylist.size()==0}">
		<tr><td style="font-size: 15px;color: green;text-align: center" colspan="4">User doesn't added any entry till now!! </td></tr>
		</c:if>
		<c:forEach items="${entrylist}" var="e">
			<tr> 
				<td>
				<fmt:formatDate pattern="dd/MM/yyyy" value="${e.date}"/>
				</td>
				<td><a href="./viewEntry?id=${e.id}">view</a></td>
				<td><a href="./updateEntry?id=${e.id}">update</a></td>
				<td><a href="./deleteEntry?id=${e.id}">delete</a></td>
			</tr>
		</c:forEach>
	</table>
	

	
</body>
</html>