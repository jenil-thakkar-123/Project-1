package dao;

import java.sql.*;
import java.util.*;
import connection.DBConnection;
import model.EventBooking;

public class EventBookingDao {
	
	public static List<EventBooking> getCompletedEventsByCustomer(int customerId) {
	    List<EventBooking> list = new ArrayList<>();

	    try {
	        Connection con = DBConnection.createConnection();
	        String sql = "SELECT * FROM event_booking WHERE customer_id=? AND status='completed'";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, customerId);

	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            EventBooking eb = new EventBooking();
	            eb.setId(rs.getInt("id"));
	            eb.setCustomerId(rs.getInt("customer_id"));
	            eb.setEid(rs.getInt("eid"));
	            eb.setEventName(rs.getString("event_name"));
	            eb.setBookingDate(rs.getDate("booking_date"));
	            eb.setStatus(rs.getString("status"));

	            list.add(eb);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}

        public static List<EventBooking> getCompletedBookingsByEvent(int eid) {
            List<EventBooking> list = new ArrayList<>();
            try {
                Connection conn = DBConnection.createConnection();
                String sql = "SELECT * FROM appointment WHERE eid=? AND status='accept'";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setInt(1, eid);

                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    EventBooking eb = new EventBooking();
                    eb.setId(rs.getInt("aid"));
                    eb.setCustomerId(rs.getInt("cid"));
                    eb.setEventName(rs.getString("ename"));
                    eb.setBookingDate(rs.getDate("date"));
                    eb.setStatus(rs.getString("status"));
                    list.add(eb);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
            return list;
        }
        public static void addCompletedEvent(int customerId, int eid, String eventName, java.sql.Date bookingDate, String status) {
            try {
                Connection conn = DBConnection.createConnection();
                String sql = "INSERT INTO event_booking(customer_id, eid, event_name, booking_date, status) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setInt(1, customerId);
                pst.setInt(2, eid);
                pst.setString(3, eventName);
                pst.setDate(4, bookingDate);
                pst.setString(5, status);
                pst.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

}
