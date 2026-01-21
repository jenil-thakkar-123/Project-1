package Controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import dao.EventDao;

@WebServlet(name = "DeleteEvent", urlPatterns = {"/DeleteEvent"})
public class DeleteEvent extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public DeleteEvent() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
        boolean deleted = EventDao.deleteEvent(id);

        if (deleted) {
            System.out.println("Event Deleted, ID = " + id);
            response.sendRedirect("admin-events.jsp?msg=deleted");
        } else {
            System.out.println("Failed to delete event, ID = " + id);
            response.sendRedirect("admin-events.jsp?msg=error");
        }
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}
}
