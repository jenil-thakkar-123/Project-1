<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="dao.EventDao"%>
<%@ page import="model.Customer"%>
<%@ page import="model.Event"%>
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
    Event b1 = EventDao.getEventById(eid);
%>

<section class="contact-form-wrap section">
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-lg-6">
                <div class="section-title text-center">
                    <h2 class="text-md mb-2">Book Appointment <%=b1.getName()%></h2>
                    <div class="divider mx-auto my-4"></div>
                </div>
            </div>
        </div>

        <div class="row">
            <div class="col-lg-12 col-md-12 col-sm-12">

                  <%
                    if(request.getAttribute("error") != null){
                %>
                    <div class="alert alert-danger">
                        <%= request.getAttribute("error") %>
                    </div>
                <%
                    } else if(request.getAttribute("msg") != null){
                %>
                    <div class="alert alert-success">
                        <%= request.getAttribute("msg") %>
                    </div>
                <%
                    }
                %>

                <form id="contact-form" class="contact__form" method="post"
                    action="AppointmentController">
                    <input name="cid" type="hidden" value="<%=c.getCid()%>">
                    <input name="eid" type="hidden" value="<%=b1.getEid()%>">
                  

                    <div class="row">
                        <div class="col-lg-12">
                            <div class="form-group">
                                <input name="disease" type="text" class="form-control"
                                    placeholder="Enter Disease" required>
                            </div>
                        </div>
                    </div>

                    <div class="row">
                        <div class="col-lg-12">
                            <div class="form-group">
                                <input name="date" type="date" class="form-control" required>
                            </div>
                        </div>
                    </div>

                    <div class="text-center">
                        <input class="btn btn-main btn-round-full" name="action"
                            type="submit" value="book">
                    </div>
                </form>
            </div>
        </div>
    </div>
</section>
</body>
</html>