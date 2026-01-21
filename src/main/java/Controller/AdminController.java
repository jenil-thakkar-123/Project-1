package Controller;

import javax.servlet.ServletException; 
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet implementation class AdminController
 */
@WebServlet("/AdminController")
public class AdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		if (action.equalsIgnoreCase("login")) {
			String email = "admin@gmail.com";
			String pass = "admin@123";
			
			if (request.getParameter("email").equals(email) && request.getParameter("password").equals(pass)) {
				HttpSession session = request.getSession();
				session.setAttribute("email", email);
				session.setAttribute("msg", "Login Successful!");
		        response.sendRedirect("admin-home.jsp");
			} else {	
				 HttpSession session = request.getSession();
	          	 session.setAttribute("emsg", "Email id and password is wrong!.");
	             response.sendRedirect("admin-login.jsp");
			} 
		}
	}
	}

