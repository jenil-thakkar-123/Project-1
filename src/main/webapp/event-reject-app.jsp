<%@page import="javax.mail.MessagingException"%>
<%@page import="send_mail.Emailsender"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="dao.AppointmentDao"%>    
<%@page import="model.Appointment"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
    int aid = Integer.parseInt(request.getParameter("aid"));
    boolean ok = AppointmentDao.updateStatusByAid(aid, "Rejected");

    if (ok) {
        Appointment app = AppointmentDao.getAppointmentByAid(aid);
        if (app != null) {
            String message = "Hello " + app.getCname() + ",\n\n" +
                             "Sorry! Your appointment" + app.getEname() + 
                             " on " + app.getDate() + " has been REJECTED.\n\n" +
                             "Please try booking another date.\n\nRegards,\nYour Clinic";
            try {
                Emailsender.confirmAppByEvent(app.getEmail(), "Appointment Rejected", message);
            } catch (MessagingException e) {
                e.printStackTrace();
            }
        }
    }
    response.sendRedirect("event-pending-appointment.jsp?msg=rejected");
%>

</body>
</html>