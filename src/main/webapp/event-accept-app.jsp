<%@page import="javax.mail.MessagingException"%>
<%@page import="send_mail.Emailsender"%>
<%@page import="model.Appointment"%>
<%@page import="dao.AppointmentDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
    int aid = Integer.parseInt(request.getParameter("aid"));
    boolean ok = AppointmentDao.updateStatusByAid(aid, "accept");

    if (ok) {
        Appointment app = AppointmentDao.getAppointmentByAid(aid);
        if (app != null) {
            String message = "Hello " + app.getCname() + ",\n\n" +
                             " Your appointment with" + app.getEname() + 
                             " on " + app.getDate() + " has been ACCEPTED.\n\n"  ;
            try {
                Emailsender.confirmAppByEvent(app.getEmail(), "Appointment accepted", message);
            } catch (MessagingException e) {
                e.printStackTrace();
            }
        }
    }
    response.sendRedirect("event-pending-appointment.jsp?msg=accepted");
%>


</body>
</html>