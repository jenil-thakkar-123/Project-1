package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Feedback;
import connection.DBConnection;


public class FeedbackDao {

    public static int saveFeedback(Feedback f) {
        int status = 0;
        try {
            Connection con = DBConnection.createConnection();
            String sql = "INSERT INTO feedback(customer_name, email, event_name, rating, suggestion, anonymous) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, f.getCustomerName());
            pst.setString(2, f.getEmail());
            pst.setString(3, f.getEventName());
            pst.setInt(4, f.getRating());
            pst.setString(5, f.getSuggestion());
            pst.setBoolean(6, f.isAnonymous());
            status = pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
    public static List<Feedback> getAllfeedbacks() {
		List<Feedback> list = new ArrayList<Feedback>();
		try {
			Connection conn = DBConnection.createConnection();
			String sql = "select * from feedback";
			PreparedStatement pst = conn.prepareStatement(sql);
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				Feedback f = new Feedback();
				f.setFid(rs.getInt("fid"));
				f.setCustomerName(rs.getString("customer_name"));
				f.setEmail(rs.getString("email"));
				f.setEventName(rs.getString("event_name"));
				f.setRating(rs.getInt("rating"));
				f.setSuggestion(rs.getString("suggestion"));
				f.setAnonymous(rs.getBoolean("anonymous"));
				list.add(f);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
