<%@page import="model.Event"%>
<%@page import="dao.EventDao"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="customer-header.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Events by Category</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<%
    String category = request.getParameter("category");
    if(category == null) category = "";
    List<Event> blist = EventDao.getEventsByCategory(category);
%>

<section class="section">
    <div class="container">
        <h2 class="text-center mb-4">Events in <%=category%></h2>
        <div class="row">
            <% if(blist != null && !blist.isEmpty()) {
                for(Event b : blist) { %>
                    <div class="col-md-3 text-center mb-4">
                        <div class="card" style="padding:10px; border:1px solid #ddd; border-radius:10px;">
                            <img src="img/<%=b.getImage()%>" alt="Event" style="width:100%; height:200px; object-fit:cover; border-radius:10px;">
                            <h4 class="mt-2"><%=b.getName()%></h4>
                            <p><%=b.getCategory()%></p>
                            <a href="appointment-book.jsp?eid=<%=b.getEid()%>" class="btn btn-main btn-round-full">Book Appointment</a>
                        </div>
                    </div>
            <% } } else { %>
                <div class="col-12 text-center">
                    <h4>No Events found in this category!</h4>
                </div>
            <% } %>
        </div>
    </div>
</section>

</body>
</html>
