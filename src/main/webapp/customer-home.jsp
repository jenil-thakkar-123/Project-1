<%@page import="model.Event"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@include file="customer-header.jsp"%>
<%@page import="dao.EventDao"%>
<%@page import="java.util.List"%>  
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
    <div class="alert alert-success text-center"><%= msg %></div>
<%
session.removeAttribute("msg");
}
%>
    <div style="text-align:center; margin-top:150px;"> 
       <h1>🎉 Welcome to Customer Home 🎉</h1>
   <p>Login successful! Now you are on Customer Home Page.</p>
   	<section class="section events">
		<div class="container">
			<div class="row justify-content-center">
				<div class="col-lg-6 text-center">
					<div class="section-title">
						<div class="divider mx-auto my-4"></div>
					</div>
				</div>
			</div>


			<div class="row shuffle-wrapper portfolio-gallery">
				<%
				List<Event> list = EventDao.getAllEvents();
				%>
				<%
				for (Event b1 : list) {
				%>
				<div class="col-lg-3 col-sm-6 col-md-6 mb-4 shuffle-item"
					data-groups="[&quot;cat1&quot;,&quot;cat2&quot;]">
					<div class="position-relative event-inner-box">
						<div class="event-profile">
							<div class="event-img">
								<img src="img/<%=b1.getImage()%>" height="100" alt="event-image"
									class="img-fluid w-100">
							</div>
						</div>
						<div class="content mt-3">
							<h4 class="mb-0">
								<a href="event-single.jsp?eid=<%=b1.getEid()%>"><%=b1.getName()%></a>
							</h4>
							<p><%=b1.getCategory()%></p>
						</div>
					</div>
				</div>
				<%
				}
				%>
			</div>

		</div>
	</section>
   </div>
</body>
</html>