<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Login</title>
<%@ include file="header.jsp" %>
</head>
<body>
<%
String msg = (String) session.getAttribute("msg");
String emsg = (String) session.getAttribute("emsg");
%>

<% if (msg != null) { %>
    <div class="alert alert-success text-center"><%= msg %></div>
<% session.removeAttribute("msg"); } %>

<% if (emsg != null) { %>
    <div class="alert alert-danger text-center"><%= emsg %></div>
<% session.removeAttribute("emsg"); } %>

<section class="contact-form-wrap section">
    <div class="container">
        <form method="post" action="AdminController">

             <input name="email" type="email"
       class="form-control" placeholder="Your Email" />

<input name="password" type="password"
       class="form-control" placeholder="Your Password" />
             

            <div class="text-center">
                <input type="submit" name="action" value="login"
                       class="btn btn-main btn-round-full">
            </div>

        </form>
    </div>
</section>

</body>
</html>
