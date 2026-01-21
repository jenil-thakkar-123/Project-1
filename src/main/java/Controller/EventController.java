package Controller;

import java.io.IOException;
import java.util.Random;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import model.Event;
import send_mail.Emailsender;
import javax.mail.MessagingException;
import java.io.File;

import dao.CustomerDao;
import dao.EventDao;

@WebServlet("/EventController")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 512, maxFileSize = 1024 * 1024 * 512, maxRequestSize = 1024 * 1024
		* 512)
public class EventController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public EventController() {
		super();
	}

	private String extractfilename(Part file) {
		String cd = file.getHeader("content-disposition");
		String[] items = cd.split(";");
		for (String string : items) {
			if (string.trim().startsWith("filename")) {
				return string.substring(string.indexOf("=") + 2, string.length() - 1);
			}
		}
		return "";
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("action");
		if (action == null) {
			response.sendRedirect("event-login.jsp");
			return;
		}
		if (action.equalsIgnoreCase("register")) {
			String savePath = getServletContext().getRealPath("img");
			File fileSaveDir = new File(savePath);
			if (!fileSaveDir.exists()) {
				fileSaveDir.mkdirs();
			}

			Part file1 = request.getPart("image");
			String fileName = extractfilename(file1);
			if (fileName != null && !fileName.isEmpty()) {
				file1.write(savePath + File.separator + fileName);
			}
			Event b = new Event();
			b.setImage(fileName);
			b.setName(request.getParameter("name"));
			b.setAddress(request.getParameter("address"));
			b.setEmail(request.getParameter("email"));
			b.setPassword(request.getParameter("password"));
			b.setContact(Long.parseLong(request.getParameter("contact")));
			b.setCategory(request.getParameter("category"));
			if (EventDao.isEmailExist(b.getEmail())) {
				HttpSession session = request.getSession();
				session.setAttribute("emsg", "Email already registered!");
				response.sendRedirect("event-registration.jsp");

			} else {
				EventDao.insertEvent(b);
				HttpSession session = request.getSession();
				session.setAttribute("msg", "Registration successful!");
				response.sendRedirect("event-login.jsp");
			}
		}

		else if (action.equalsIgnoreCase("login")) {
			String email = request.getParameter("email");
			String pass = request.getParameter("password");
			Event b = EventDao.eventLogin(email, pass);
			if (b != null) {
				HttpSession session = request.getSession();
				session.setAttribute("data", b);
				session.setAttribute("eid", b.getEid());
				session.setAttribute("msg", "Login Successful!");
				response.sendRedirect("event-home.jsp");
			} else {
				HttpSession session = request.getSession();
				session.setAttribute("emsg", "Email id and password is wrong!.");
				response.sendRedirect("event-login.jsp");
			}
		} else if (action.equalsIgnoreCase("update")) {
			String savePath = getServletContext().getRealPath("img");
			File fileSaveDir = new File(savePath);
			if (!fileSaveDir.exists()) {
				fileSaveDir.mkdirs();
			}

			Part file1 = request.getPart("image");
			String newImage = extractfilename(file1);
			String oldImage = request.getParameter("oldImage");

			if (newImage != null && !newImage.isEmpty()) {
				file1.write(savePath + File.separator + newImage);
			} else {
				newImage = oldImage;
			}
			Event b = new Event();
			b.setEid(Integer.parseInt(request.getParameter("eid")));
			b.setImage(newImage);
			b.setName(request.getParameter("name"));
			b.setAddress(request.getParameter("address"));
			b.setEmail(request.getParameter("email"));
			b.setContact(Long.parseLong(request.getParameter("contact")));
			b.setCategory(request.getParameter("category"));
			b.setEid(Integer.parseInt(request.getParameter("eid")));
			EventDao.updateEventProfile(b);
			HttpSession session = request.getSession();
			session.setAttribute("data", b);
			session.setAttribute("msg", "Profile updated successfully!");
			response.sendRedirect("event-profile.jsp");

		} 
		else if(action.equalsIgnoreCase("change password")){
			String email =request.getParameter("email");
			String op=request.getParameter("op");
			String np=request.getParameter("np");
			String cnp=request.getParameter("cnp");
			boolean flag =EventDao.checkOldPassword(email, op);
			if (flag == true) {
				if (np.equals(cnp)) {
				EventDao.updatepassword(email,cnp);
			    HttpSession session = request.getSession();
				session.setAttribute("msg", "Password changed successfully!");
				session.removeAttribute("data"); 
				session.removeAttribute("eid");
				response.sendRedirect("event-login.jsp");
				} else {
					request.setAttribute("emsg", "New Password and Confirm Password not matched!");
					request.getRequestDispatcher("event-change-password.jsp").forward(request, response);
				}
			} else {
				request.setAttribute("msg", "Old password  incorrect");
				request.getRequestDispatcher("event-change-password.jsp").forward(request, response);
			}
		}
		else if (action.equalsIgnoreCase("sendOTP")) {
            String email = request.getParameter("email");
            if (email == null || email.trim().isEmpty()) {
                request.setAttribute("msg", "Email required");
                request.getRequestDispatcher("event-forgot-password.jsp")
                        .forward(request, response);
                return;
            }
            if (!EventDao.isEmailExist(email)) {
                request.setAttribute("msg", "Email not registered");
                request.setAttribute("email", email);
                request.getRequestDispatcher("event-forgot-password.jsp")
                        .forward(request, response);
                return;
            }
            int otp = 100000 + new Random().nextInt(900000);
            try {
                Emailsender.sendotp(email, otp);

                HttpSession session = request.getSession();
                session.setAttribute("otp", otp);
                session.setAttribute("email", email);
                response.sendRedirect("event-verify-otp.jsp");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        else if (action.equalsIgnoreCase("verify")) {
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("otp") == null) {
                request.setAttribute("msg", "Session expired. Try again.");
                request.getRequestDispatcher("event-forgot-password.jsp")
                        .forward(request, response);
                return;
            }
            int sessionOtp = (int) session.getAttribute("otp");
            int userOtp = Integer.parseInt(request.getParameter("otp2"));
            if (sessionOtp == userOtp) {
                request.setAttribute("email", session.getAttribute("email"));
                request.getRequestDispatcher("event-new-pass.jsp")
                        .forward(request, response);
            } else {
                request.setAttribute("msg", "OTP not matched");
                request.getRequestDispatcher("event-verify-otp.jsp")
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
                response.sendRedirect("event-login.jsp");

            } else {
                request.setAttribute("email", email);
                request.setAttribute("msg", "New Password & Confirm Password not matched");
                request.getRequestDispatcher("event-new-password.jsp")
                       .forward(request, response);
            }
        }

    }
}