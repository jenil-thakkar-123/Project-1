<%@page import="dao.AppointmentDao"%>
<%@page import="model.Appointment"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="customer-header.jsp" %>

<%
int cid = (Integer)session.getAttribute("cid");
List<Appointment> list = AppointmentDao.getPendingAppointmentsBycid(cid);
%>

<div class="container mt-4">
  <h2>Your Appointments</h2>
  <table class="table table-bordered">
    <thead>
      <tr>
        <th>Event Name</th>
        <th>Date</th>
        <th>Disease</th>
        <th>Status</th>
        <th>Action</th>
      </tr>
    </thead>
    <tbody>
      <% for(Appointment a : list) { %>
      <tr>
        <td><%= a.getEname() %></td>
        <td><%= a.getDate() %></td>
        <td><%= a.getStatus() %></td>
        <td>
          <% if(!a.getStatus().equalsIgnoreCase("cancelled")) { %>
          <form action="AppointmentController" method="post" style="display:inline;">
              <input type="hidden" name="action" value="cancel">
              <input type="hidden" name="aid" value="<%= a.getAid() %>">
              <button type="submit" class="btn btn-danger btn-sm">Cancel</button>
          </form>
          <% } else { %>
            <span style="color:red;">Cancelled</span>
          <% } %>
        </td>
      </tr>
      <% } %>
    </tbody>
  </table>
</div>
    