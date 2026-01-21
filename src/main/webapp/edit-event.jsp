<%@page import="dao.EventDao"%>
<%@page import="model.Event"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<%
    int eid = Integer.parseInt(request.getParameter("eid"));
    Event e = EventDao.getEventById(eid);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Event</title>
<link rel="stylesheet" href="admin/css/bootstrap.min.css">
</head>
<body class="p-4">

<div class="container">
    <h2 class="mb-4">Edit Event Details</h2>

<form action="<%= request.getContextPath() %>/UpdateEvent"  method="post"  enctype="multipart/form-data">
        <!-- Hidden fields -->
        <input type="hidden" name="eid" value="<%= e.getEid() %>">
        <input type="hidden" name="oldImage" value="<%= e.getImage() %>">

        <div class="mb-3">
            <label>Name:</label>
            <input type="text" name="name" class="form-control" value="<%= e.getName() %>" required>
        </div>

        <div class="mb-3">
            <label>Address:</label>
            <input type="text" name="address" class="form-control" value="<%= e.getAddress() %>" required>
        </div>

        <div class="mb-3">
            <label>Email:</label>
            <input type="text" name="email" class="form-control" value="<%=e.getEmail() %>" required>
        </div>

        <div class="mb-3">
            <label>Contact:</label>
            <input type="text" name="contact" class="form-control" value="<%= e.getContact() %>" required>
        </div>

        <div class="mb-3">
            <label>Category:</label>
            <input type="text" name="category" class="form-control" value="<%= e.getCategory() %>" required>
        </div>

        <div class="mb-3">
            <label>Old Image:</label><br>
            <img src="<%=request.getContextPath()%>/img/<%= e.getImage() %>" width="120" height="120" class="mb-2"><br>
            <label>Upload New Image (optional):</label>
            <input type="file" name="image" class="form-control">
        </div>

        <button type="submit" class="btn btn-primary">Update Event</button>
        <a href="admin-events.jsp" class="btn btn-secondary">Cancel</a>
    </form>
</div>

</body>
</html>
