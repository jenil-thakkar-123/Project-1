<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@include file="customer-header.jsp"%>
<%@page import="model.Appointment"%>
<%@page import="java.util.List"%>
<%@page import="dao.AppointmentDao"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div class="container">
		<table class="table table-bordered">
			<thead>
				<tr>
					<th>Event Name</th>
					<th>Category</th>
					<th>Event Address</th>
					<th>Status</th>
					<th>Date</th>
					<th>Cancel</th>
				</tr>
			</thead>
			<tbody>
				<%
				List<Appointment> list = AppointmentDao.getPendingAppointmentsBycid(c.getCid());
				%>
				<%
				for (Appointment a : list) {
				%>
				<tr>
					<td><%=a.getEname()%></td>
					<td><%=a.getEcategory()%></td>
					<td><%=a.getEaddress()%></td>
					<td><%=a.getStatus()%></td>
					<td><%=a.getDate()%></td>
					<td><a href="customer-cancel-app.jsp?aid=<%=a.getAid() %>" class="btn btn-main btn-round-full">Cancel</a></td>
				</tr>
				<%
				}
				%>
			</tbody>
		</table>
	</div>
</body>
</html>