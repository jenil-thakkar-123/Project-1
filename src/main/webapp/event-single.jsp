<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="dao.EventDao"%>
<%@page import="model.Event"%>
<%@include file="customer-header.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	int eid = Integer.parseInt(request.getParameter("eid"));
	%>
	<%
	Event b1 = EventDao.getEventById(eid);
	%>
	<section class="section event-single">
		<div class="container">
			<div class="row">
				<div class="col-lg-4 col-md-6">
					<div class="event-img-block">
						<img src="img/<%=b1.getImage()%>" height="100" alt=""
							class="img-fluid w-100">

						<div class="info-block mt-4">
							<h4 class="mb-0"><%=b1.getName()%></h4>
						</div>
					</div>
				</div>

				<div class="col-lg-8 col-md-6">
					<div class="event-details mt-4 mt-lg-0">
						<h2 class="text-md">Introducing to myself</h2>
						<div class="divider my-4"></div>
						<p>An event introduction welcomes the audience, sets the tone for the event, 
						and provides essential context by stating the event's purpose and goals. 
						It should also express thanks, create excitement, 
						and introduce speakers or special guests to make the audience feel included and
						 engaged from the start.</p>
				

						<a href="customer-appointment.jsp?eid=<%=eid%>"
							class="btn btn-main-2 btn-round-full mt-3">Make an Appoinment<i
							class="icofont-simple-right ml-2  "></i></a>
					</div>
				</div>
			</div>
		</div>
	</section> 
</body>
</html>