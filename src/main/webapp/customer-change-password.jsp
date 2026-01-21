<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@include file="customer-header.jsp"%>
  <%@ page import="model.Event" %> 
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
Customer b = (Customer) session.getAttribute("data");
if (b == null) {
    response.sendRedirect("event-login.jsp");
    return;
}

String msg = (String) request.getAttribute("msg");
String emsg = (String) request.getAttribute("emsg");
%>

<% if (msg != null) { %>
    <div class="alert alert-success text-center"><%= msg %></div>
<% } %>

<% if (emsg != null) { %>
    <div class="alert alert-danger text-center"><%= emsg %></div>
<% } %>

<section class="contact-form-wrap section">
		<div class="container">
			<div class="row justify-content-center">
				<div class="col-lg-6">
					<div class="section-title text-center">
						<h2 class="text-md mb-2">password change</h2>
						<div class="divider mx-auto my-4"></div>
					</div>
				</div>
			</div>
			<div class="row">
				<div class="col-lg-12 col-md-12 col-sm-12">
					<form id="contact-form" class="contact__form " method="post"
						action="CustomerController">
						<div class="row">
							<input name="email" id="name" type="hidden" class="form-control"
								value="<%= c.getEmail()%>">
							<div class="col-lg-12">
								<div class="form-group">
									<input name="op" id="name" type="text" class="form-control"
										placeholder="Old Password">
								</div>
							</div>
							<div class="col-lg-12">
								<div class="form-group">
									<input name="np" id="name" type="text" class="form-control"
										placeholder="New Password">
								</div>
							</div>
							<div class="col-lg-12">
								<div class="form-group">
									<input name="cnp" id="name" type="text" class="form-control"
										placeholder="Confirm New Password">
								</div>
							</div>


						</div>

						<div class="text-center">
							<input class="btn btn-main btn-round-full" name="action"
								type="submit" value="change password"></input>
						</div>
					</form>
				</div>
			</div>
		</div>
	</section>
</body>
</html>