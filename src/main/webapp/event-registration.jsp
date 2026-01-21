<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="header.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Event Registration</title>
</head>

<body>
<%
String emsg = (String) session.getAttribute("emsg");
%>
<% if (emsg != null) { %>
    <div class="alert alert-danger text-center"><%= emsg %></div>
<% session.removeAttribute("emsg"); } %>


<section class="contact-form-wrap section">
  <div class="container">
    <div class="row justify-content-center">
      <div class="col-lg-6">
        <div class="section-title text-center">
          <h2 class="text-md mb-2">Event Registration</h2>
          <div class="divider mx-auto my-4"></div>
        </div>
      </div>
    </div>

    <div class="row">
      <div class="col-lg-12 col-md-12 col-sm-12">

        <form id="registerForm" method="post" action="EventController" enctype="multipart/form-data">
          <input type="hidden" name="action" value="register">

          <div class="row">

            <div class="col-lg-6">
              <div class="form-group">
                <input name="image" type="file" class="form-control" required>
              </div>
            </div>

            <div class="col-lg-6">
              <div class="form-group">
                <input name="name" type="text" class="form-control" placeholder="Your Full Name" required>
              </div>
            </div>

            <div class="col-lg-6">
              <div class="form-group">
                <input name="address" type="text" class="form-control" placeholder="Your Address" required>
              </div>
            </div>

            <div class="col-lg-6">
              <div class="form-group">
                <input name="email" type="email" class="form-control" placeholder="Your Email" required>
              </div>
            </div>

            <div class="col-lg-6">
              <div class="form-group">
                <input name="password" type="password" class="form-control" placeholder="Your Password" required>
              </div>
            </div>

            <div class="col-lg-6">
              <div class="form-group">
                <input name="contact" type="text" class="form-control" placeholder="Your Contact" required>
              </div>
            </div>

            <div class="col-lg-6">
              <div class="form-group">
                <input name="category" type="text" class="form-control" placeholder="Your Category" required>
              </div>
            </div>

          </div>

          <div class="text-center">
            <button type="submit" class="btn btn-main btn-round-full">Register</button>
          </div>

        </form>

      </div>
    </div>
  </div>
</section>

</body>
</html>
