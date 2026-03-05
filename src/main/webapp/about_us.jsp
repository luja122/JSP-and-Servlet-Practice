<%@page import="org.apache.catalina.Session"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>About us</title>
</head>
<body>
<% String name = (String)session.getAttribute("name"); %>
<h1>Welcome:<%= name %>></h1>
<a href="profile.jsp">profile</a>
<a href="home.jsp">home</a>
<a href="logout">logout</a>
</body>
</html>