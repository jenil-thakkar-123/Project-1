<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="customer-header.jsp" %>
<%@page import="java.util.List"%>
<%@page import="model.Event"%>
<%@page import="dao.EventDao"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Our Events</title>
<style>
.container { padding: 30px; }
.btn { padding: 8px 16px; margin: 5px; background: #007bff; color: white; border: none; border-radius: 5px; text-decoration: none;}
.btn:hover { background: #0056b3; }
.doctor-card { border: 1px solid #ccc; padding: 10px; border-radius: 10px; text-align: center; margin: 10px;}
</style>
</head>
<body>

<div class="container">

  <div align="center">
   <a href="customer-events.jsp.jsp" class="btn">All</a>
<a href="customer-events.jsp?category=Marriage" class="btn">Marriage</a>
<a href="customer-events.jsp?category=birthday" class="btn">birthday</a>
   
  </div>
  <hr>

  <%
    String category = request.getParameter("category");
    List<Event> Events = null;

    if (category != null && !category.trim().isEmpty()) {
        Events = EventDao.getEventsByCategory("category");
    } else {
        Events = EventDao.getAllEvents();
    }
  %>

  <div class="row" style="display:flex; flex-wrap:wrap; justify-content:center;">
  <% if (Events != null && !Events.isEmpty()) {
         for (Event b : Events) { %>
      <div class="event-card" style="width:200px;">
        <img src="img<%= b.getImage()%>" style="width:100%; height:150px; object-fit:cover;">
        <h4><%= b.getName()%></h4>
        <p><b><%= b.getCategory()%></b></p>
        <a href="appointment-book.jsp?eid=<%= b.getEid()%>" class="btn">Book Appointment</a>
      </div>
  <%   }
     } else { %>
     <h4 style="text-align:center;">No doctors found in this category.</h4>
  <% } %>
  </div>
</div>

</body>
</html>
