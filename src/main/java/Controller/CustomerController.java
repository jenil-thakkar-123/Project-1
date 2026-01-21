package Controller;

import java.io.IOException;  
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Customer;
import send_mail.Emailsender;
import java.util.Random;
import javax.mail.MessagingException;
import dao.CustomerDao;
import dao.EventDao;


@WebServlet("/CustomerController")
public class CustomerController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
    public CustomerController() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action=request.getParameter("action");
		if(action == null) {
		    request.setAttribute("emsg", "Invalid action request!");
		    request.getRequestDispatcher("customer-login.jsp").forward(request, response);
		    return;
		}
		if(action.equalsIgnoreCase("register")) {
			Customer c =new Customer();
			c.setName(request.getParameter("name"));
            c.setAddress(request.getParameter("address"));
            c.setEmail(request.getParameter("email"));
            c.setPassword(request.getParameter("password"));
            c.setContact(Long.parseLong(request.getParameter("contact")));
            if (CustomerDao.isEmailExist(c.getEmail())) {
    			HttpSession session = request.getSession();
    			session.setAttribute("emsg", "Email already registered!");
    			response.sendRedirect("customer-registration.jsp");
    			}
    		else {
    			CustomerDao.insertcustomer(c);
    			HttpSession session =request.getSession();
    			session.setAttribute("msg", "Registration successful!");
    			response.sendRedirect("customer-login.jsp");
    		}
        }
		else if(action.equalsIgnoreCase("login")) {
			String email=request.getParameter("email");
			String password=request.getParameter("password");
			Customer c=CustomerDao.customerLogin(email, password);
			if(c!=null) {
				 HttpSession session = request.getSession();
	             session.setAttribute("data",c);
	             session.setAttribute("customerId", c.getCid()); 
	             session.setAttribute("msg", "Login Successful!");
	             response.sendRedirect("customer-home.jsp");
	             
			}
	           else {
	        	 HttpSession session = request.getSession();
	          	 session.setAttribute("emsg", "Email id and password is wrong!.");
	             response.sendRedirect("customer-login.jsp");
			}
		}
			else if(action.equalsIgnoreCase("update")) {
				Customer c=new Customer();
				c.setCid(Integer.parseInt(request.getParameter("cid")));
				c.setName(request.getParameter("name"));
				c.setAddress(request.getParameter("address"));
				c.setEmail(request.getParameter("email"));
				c.setContact(Long.parseLong(request.getParameter("contact")));
				CustomerDao.updateCustomerProfile(c);
				HttpSession session = request.getSession();
				session.setAttribute("data",c);
				session.setAttribute("msg", "Profile updated successfully!");
				response.sendRedirect("customer-profile.jsp");
			}
			else if(action.equalsIgnoreCase("change password")){
				String email =request.getParameter("email");
				String op=request.getParameter("op");
				String np=request.getParameter("np");
				String cnp=request.getParameter("cnp");
				boolean flag =CustomerDao.checkOldPassword(email, op);
				if (flag == true) {
					if (np.equals(cnp)) {
					 CustomerDao.updatepassword(email,cnp);
				    HttpSession session = request.getSession();
					session.setAttribute("msg", "Password changed successfully!");
					session.removeAttribute("data"); 
					session.removeAttribute("eid");
					response.sendRedirect("customer-login.jsp");
					} else {
						request.setAttribute("emsg", "New Password and Confirm Password not matched!");
						request.getRequestDispatcher("customer-change-password.jsp").forward(request, response);
					}
				} else {
					request.setAttribute("msg", "Old password  incorrect");
					request.getRequestDispatcher("customer-change-password.jsp").forward(request, response);
				}
			}
			else if (action.equalsIgnoreCase("sendOTP")) {
	            String email = request.getParameter("email");
	            if (email == null || email.trim().isEmpty()) {
	                request.setAttribute("msg", "Email required");
	                request.getRequestDispatcher("customer-forgot-password.jsp").forward(request, response);
	                return;
	            }
	            if (!EventDao.isEmailExist(email)) {
	                request.setAttribute("msg", "Email not registered");
	                request.setAttribute("email", email);
	                request.getRequestDispatcher("customer-forgot-password.jsp").forward(request, response);
	                return;
	            }
	            int otp = 100000 + new Random().nextInt(900000);
	            try {
	                Emailsender.sendotp(email, otp);
	                HttpSession session = request.getSession();
	                session.setAttribute("otp", otp);
	                session.setAttribute("email", email);
	                response.sendRedirect("customer-verify-otp.jsp");
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	        else if (action.equalsIgnoreCase("verify")) {
	            HttpSession session = request.getSession(false);
	            if (session == null || session.getAttribute("otp") == null) {
	                request.setAttribute("msg", "Session expired. Try again.");
	                request.getRequestDispatcher("customer-forgot-password.jsp")
	                        .forward(request, response);
	                return;
	            }
	            int sessionOtp = (int) session.getAttribute("otp");
	            int userOtp = Integer.parseInt(request.getParameter("otp2"));
	            if (sessionOtp == userOtp) {
	                request.setAttribute("email", session.getAttribute("email"));
	                request.getRequestDispatcher("customer-new-pass.jsp")
	                        .forward(request, response);
	            } else {
	                request.setAttribute("msg", "OTP not matched");
	                request.getRequestDispatcher("customer-verify-otp.jsp")
	                        .forward(request, response);
	            }
	        }
	        else if (action.equalsIgnoreCase("new password")) {
	            String email = request.getParameter("email");
	            String np = request.getParameter("np");
	            String cnp = request.getParameter("cnp");

	            if (np.equals(cnp)) {
	                EventDao.updatepassword(email, np);
	                HttpSession session = request.getSession(false);
	                if (session != null) {
	                    session.invalidate();
	                }
	                response.sendRedirect("customer-login.jsp");

	            } else {
	                request.setAttribute("email", email);
	                request.setAttribute("msg", "New Password & Confirm Password not matched");
	                request.getRequestDispatcher("customer-new-password.jsp")
	                       .forward(request, response);
	            }
	        }

	}
}
