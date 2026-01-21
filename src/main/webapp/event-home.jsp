<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="event-header.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Event Home</title>
</head>
<body>

<%
String msg = (String) session.getAttribute("msg");
if (msg != null) {
%>
    <div class="alert alert-success text-center"><%= msg %></div>
<%
session.removeAttribute("msg");
}
%>

<div style="text-align:center; margin-top:150px;"> 
   <h1>🎉 Welcome to Event Home 🎉</h1>
   <p>Login successful! Now you are on Event Home Page.</p>
</div>

</body>
</html>
