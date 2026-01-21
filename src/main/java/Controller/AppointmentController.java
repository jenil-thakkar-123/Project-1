package Controller;

import java.io.IOException; 
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Appointment;
import model.Customer;
import model.Event;
import send_mail.Emailsender;

import java.io.IOException;
import java.sql.Date;
import javax.mail.MessagingException;
import dao.AppointmentDao;
import dao.CustomerDao;
import dao.EventBookingDao;
import dao.EventDao;


@WebServlet("/AppointmentController")
public class AppointmentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public AppointmentController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  String action = request.getParameter("action");
		    if (action.equalsIgnoreCase("book")) {
		        int eid = Integer.parseInt(request.getParameter("eid"));
		        int cid = Integer.parseInt(request.getParameter("cid"));
		        String bookingDate = request.getParameter("date");
		        Date date = Date.valueOf(bookingDate);

		        if(!AppointmentDao.isSlotAvailable(eid, date)) {
		            request.setAttribute("error", "This doctor is already booked on selected date!");
		            request.getRequestDispatcher("appointment-book.jsp?eid=" + eid).forward(request, response);
		            return;
		        }
		        Appointment a = new Appointment();
		        Event b = EventDao.getEventById(eid);
		        Customer c = CustomerDao.getCustomerById(cid);

		        a.setCid(cid);
		        a.setEid(eid);
		        a.setImage(b.getImage());
		        a.setEname(b.getName());
		        a.setEcategory(b.getCategory());
		        a.setEaddress(b.getAddress());
		        a.setCname(c.getName());
		        a.setCcontact(c.getContact()); 
		        a.setEmail(c.getEmail());
		        a.setStatus("pending");
		        a.setDate(date);
		        AppointmentDao.bookApp(a);
		        request.setAttribute("msg", "Appointment booked successfully!");
		        request.getRequestDispatcher("appointment-book.jsp?eid=" + eid).forward(request, response);
		    }
	else if (action.equalsIgnoreCase("cancel")) {
	    int aid = Integer.parseInt(request.getParameter("aid"));
	    System.out.println("Cancel clicked for appointment ID: " + aid);

	    AppointmentDao.deleteAppByAid(aid);
	    System.out.println("Appointment deleted successfully!");

	    response.sendRedirect("user_appointments.jsp?msg=cancelled");
	}
	
	else if (action.equalsIgnoreCase("accept")) {
	    int aid = Integer.parseInt(request.getParameter("aid"));
	    boolean ok = AppointmentDao.updateStatusByAid(aid, "Accepted");

	    if(ok) {
	        Appointment app = AppointmentDao.getAppointmentByAid(aid);

	        if(app != null) {

	            // INSERT INTO event_booking table
	            EventBookingDao.addCompletedEvent(
	                app.getCid(),
	                app.getEid(),
	                app.getEname(),
	                app.getDate(),
	                "Completed"
	            );

	            // Send email
	            String message = "Hello " + app.getCname() + ",\n\nYour event " +
	                             app.getEname() + " on " + app.getDate() + " is accepted.";
	            try {
	                Emailsender.confirmAppByEvent(app.getEmail(), "Accepted", message);
	            } catch (MessagingException e) {
	                e.printStackTrace();
	            }
	        }
	    }

	    response.sendRedirect("event-appointments.jsp?msg=accepted");
	}

	else if (action.equalsIgnoreCase("reject")) {
	    int aid = Integer.parseInt(request.getParameter("aid"));
	    boolean ok = AppointmentDao.updateStatusByAid(aid, "Rejected");
	    if(ok) {
	        Appointment app = AppointmentDao.getAppointmentByAid(aid);
	        if(app != null) {
	            String message = "Hello " + app.getCname() + ",\n\n" +
	                  app.getCname() + " on " + app.getDate() ;
	            try {
	                Emailsender.confirmAppByEvent(app.getEmail(), "Rejected", message);
	            } catch (MessagingException e) {
	                e.printStackTrace();
	            }	
	        }
	    }
	    response.sendRedirect("event-appointments.jsp?msg=rejected");
	}
	}
	
}
