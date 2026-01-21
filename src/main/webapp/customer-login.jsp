<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="header.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer login</title>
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

    <div class="row justify-content-center">
      <div class="col-lg-6">
        <div class="section-title text-center">
          <h2 class="text-md mb-2">Customer Login</h2>
          <div class="divider mx-auto my-4"></div>
        </div>
      </div>
    </div>

  <form method="post" action="CustomerController">
    <input type="hidden" name="action" value="login">

    <div class="form-group">
        <input type="email" name="email" class="form-control" placeholder="Your Email" required>
    </div>

    <div class="form-group">
        <input type="password" name="password" class="form-control" placeholder="Your Password" required>
    </div>

    <div class="text-center">
        <button class="btn btn-main btn-round-full" type="submit">Login</button>
    </div>
</form>
  <div class="row justify-content-center mt-4">
      <div class="col-lg-6 text-center">
        <a href="customer-forgot-password.jsp">Forgot Password ?</a>
      </div>
    </div>
  </div>
</section>
</body>
</html>