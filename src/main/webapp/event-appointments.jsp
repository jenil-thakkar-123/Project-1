<%@page import="model.Appointment"%>
<%@page import="java.util.List"%>
<%@page import="dao.AppointmentDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Event Appointments</title>
</head>
<body>
    <div class="container">
        <h2>Pending Appointments</h2>
        <%
            int eid = (Integer) session.getAttribute("eid");
            List<Appointment> list = AppointmentDao.getPendingAppointmentsByEid(eid);
            if (list.isEmpty()) {
        %>
            <p>No pending appointments found.</p>
        <%
            } else {
        %>
        <table border="1" cellpadding="10" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>Customer Name</th>
                <th>Date</th>
                <th>Status</th>
                <th>Action</th>
            </tr>
            <%
                for (Appointment a : list) {
            %>
            <tr>
                <td><%= a.getAid() %></td>
                <td><%= a.getCname() %></td>
                <td><%= a.getDate() %></td>
                <td><%= a.getStatus() %></td>
                <td>
                    <form action="AppointmentController" method="post" style="display:inline;">
                        <input type="hidden" name="aid" value="<%= a.getAid() %>">
                        <input type="hidden" name="action" value="accept">
                        <button type="submit">Accept</button>
                    </form>

                    <form action="AppointmentController" method="post" style="display:inline;">
                        <input type="hidden" name="aid" value="<%= a.getAid() %>">
                        <input type="hidden" name="action" value="reject">
                        <button type="submit">Reject</button>
                    </form>
                </td>
            </tr>
            <%
                }
            %>
        </table>
        <%
            }
        %>
    </div>
</body>
</html>
    