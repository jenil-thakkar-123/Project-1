<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@include file="customer-header.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String msg = (String) session.getAttribute("msg");
if (msg != null) {
%>
   <div class="alert alert-success" style="font-size:18px;text-align:center;">
       <%= msg %>
   </div>
<%
session.removeAttribute("msg");
}
%>

	<section class="contact-form-wrap section">
		<div class="container">
			<div class="row justify-content-center">
				<div class="col-lg-6">
					<div class="section-title text-center">
						<h2 class="text-md mb-2">Customer Profile</h2>
						<div class="divider mx-auto my-4"></div>
					</div>
				</div>
			</div>
			<div class="row">
				<div class="col-lg-12 col-md-12 col-sm-12">
					<form id="contact-form" class="contact__form" method="post" 
					action="CustomerController">
					
						<div class="row">
							<div class="col-lg-6">
								<div class="form-group">
									<input name="name" id="name" type="text" class="form-control"
										value="<%=c.getName()%>">
										
								</div>
							</div>
							<div class="col-lg-6">
								<div class="form-group">
									<input name="address" id="subject" type="text"
										class="form-control" value="<%=c.getAddress()%>">
								</div>
							</div>
							<div class="col-lg-6">
								<div class="form-group">
									<input name="email" id="email" type="text"
										class="form-control" value="<%=c.getEmail()%>">
								</div>
							</div>
								<div class="col-lg-6">
								<div class="form-group">
									<input name="contact" id="contact" type="text"
										class="form-control" value="<%=c.getContact()%>">
								</div>
							</div>
							<input name="cid" id="name" type="hidden" class="form-control"
										value="<%=c.getCid()%>">

						</div>
						<div class="text-center">
							<input class="btn btn-main btn-round-full" name="action"
								type="submit" value="update"></input>
						</div>
					</form>
				</div>
			</div>
		</div>
	</section>
</body>
</html>