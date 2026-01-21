package Controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import java.io.IOException;
import dao.EventDao;
import java.io.*;
import model.Event;


@WebServlet("/UpdateEvent")

@MultipartConfig
public class UpdateEvent extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public UpdateEvent() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  
		int eid = Integer.parseInt(request.getParameter("eid"));
	        String name = request.getParameter("name");
	        String address = request.getParameter("address");
	        String contact = request.getParameter("contact");
	        String category = request.getParameter("category");
	        String oldImage = request.getParameter("oldImage");

	        Part filePart = request.getPart("image");
	        String fileName = filePart.getSubmittedFileName();

	        String imageName = (fileName == null || fileName.isEmpty()) ? oldImage : fileName;

	        
	        if (fileName != null && !fileName.isEmpty()) {
	            String uploadPath = request.getServletContext().getRealPath("") + "uploads";
	            File uploadDir = new File(uploadPath);
	            if (!uploadDir.exists()) uploadDir.mkdir();

	            filePart.write(uploadPath + File.separator + fileName);
	        }

	        Event e = new Event();
	        e.setEid(Integer.parseInt(request.getParameter("eid")));
	        e.setName(request.getParameter("name"));
	        e.setAddress(request.getParameter("address"));
	        e.setEmail(request.getParameter("email"));
            e.setContact(Long.parseLong(request.getParameter("contact")));
	        e.setCategory(request.getParameter("category"));
	        e.setImage(imageName);
	        boolean updated = EventDao.EditEvent(e);

	        if (updated) {
	            response.sendRedirect("admin-events.jsp?msg=updated");
	        } else {
	            response.sendRedirect("admin-events.jsp?msg=error");
	        }
	    }
	}

