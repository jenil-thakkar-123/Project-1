<%@page import="model.EventBooking"%>
<%@page import="java.util.List"%>
<%@page import="dao.EventBookingDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Completed Bookings - Event Organizer</title>
<style>
body {font-family: Arial; background: #fafafa;}
h2 {text-align: center; margin-top: 20px;}
table {width: 80%; margin: 20px auto; border-collapse: collapse; background: white;
       box-shadow: 0 2px 6px rgba(0,0,0,0.1);}
th, td {padding: 12px; text-align: center; border-bottom: 1px solid #ddd;}
th {background: #28a745; color: white;}
tr:hover {background: #f1f1f1;}
</style>
</head>
</head>
<body>

<h2>Completed Bookings For My Event</h2>

<%
Integer eidObj = (Integer) session.getAttribute("eid");
if (eidObj == null) {
    out.print("<p style='color:red; text-align:center;'>Session eid is NULL </p>");
    return;
}

int eid = eidObj;  

List<EventBooking> list = EventBookingDao.getCompletedBookingsByEvent(eid);


if (list.isEmpty()) {
%>
<p style="text-align:center; color:gray;">No completed bookings found.</p>
<%
} else {
%>
<table>
<tr>
<th>Booking ID</th>
<th>Customer ID</th>
<th>Event Name</th>
<th>Booking Date</th>
<th>Status</th>
</tr>
<%
for (EventBooking eb : list) {
%>
<tr>
<td><%= eb.getId() %></td>
<td><%= eb.getCustomerId() %></td>
<td><%= eb.getEventName() %></td>
<td><%= eb.getBookingDate() %></td>
<td><%= eb.getStatus() %></td>
</tr>
<%
}
%>
</table>
<%
}
%>
</body>
</html>
