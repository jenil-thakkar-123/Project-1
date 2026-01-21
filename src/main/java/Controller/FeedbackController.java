package Controller;

import java.io.IOException; 
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Feedback;
import dao.FeedbackDao;

@WebServlet("/FeedbackController")
public class FeedbackController extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String customer = request.getParameter("customer");
        String email = request.getParameter("email");
        String event = request.getParameter("event");
        String ratingStr = request.getParameter("rating");
        String suggestion = request.getParameter("suggestion");
        boolean anonymous = request.getParameter("anonymous") != null;

        // -------------------- VALIDATION --------------------
        if (customer == null || customer.trim().isEmpty() ||
            event == null || event.trim().isEmpty() ||
            ratingStr == null || ratingStr.trim().isEmpty() ||
            suggestion == null || suggestion.trim().isEmpty()) {

            request.getSession().setAttribute("emsg", 
                "Please fill all required fields before submitting!");
            
            response.sendRedirect("feedback.jsp");
            return;
        }
        // ----------------------------------------------------

        int rating = Integer.parseInt(ratingStr);

        Feedback f = new Feedback();
        f.setCustomerName(customer);
        f.setEmail(email);
        f.setEventName(event);
        f.setRating(rating);
        f.setSuggestion(suggestion);
        f.setAnonymous(anonymous);

        int status = FeedbackDao.saveFeedback(f);

        if (status > 0) {
            request.getSession().setAttribute("msg", "Feedback Submitted Successfully!");
        } else {
            request.getSession().setAttribute("emsg", "Something went wrong!");
        }

        response.sendRedirect("feedback.jsp");
    }
}
