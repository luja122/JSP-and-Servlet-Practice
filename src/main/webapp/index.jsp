<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
request.setAttribute("name", "Luja Maharjan"); 
session.setAttribute("Session_name", "this is session with expression language ");
%>
<h3> Welcome: ${requestScope.name}</h3>
<h3> what it is ? ${sessionScope.Session_name}</h3>
<br>
<form action="output.jsp" method="post">
<input  type="text" placeholder="Name" name="name">
<br>
<input type="password" name="password" placeholder="password">
<button type="submit"> Submit</button>
</form>
</body>
</html>