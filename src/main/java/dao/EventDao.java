package dao;

import java.sql.Connection; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import connection.DBConnection;
import model.Event;

public class EventDao {
   
	public static void insertEvent(Event b) {
		try {
			Connection conn=DBConnection.createConnection();
			String sql = "insert into event(image,name,address,email,password,contact,category) values(?,?,?,?,?,?,?)";
			PreparedStatement pst = conn.prepareStatement(sql);
			pst.setString(1, b.getImage());
			pst.setString(2, b.getName());
			pst.setString(3, b.getAddress());
			pst.setString(4, b.getEmail());
			pst.setString(5, b.getPassword());
			pst.setLong(6, b.getContact());
			pst.setString(7,b.getCategory());
			pst.executeUpdate();
			System.out.println("data inserted");
		} 
      catch (Exception e) {
	  e.printStackTrace();
	}
	}
		public static boolean isEmailExist(String email) {
	        boolean status = false;
	        try {
	            Connection conn = DBConnection.createConnection();
	            String sql = "SELECT * FROM event WHERE email=?";
	            PreparedStatement pst = conn.prepareStatement(sql);
	            pst.setString(1, email);
	            ResultSet rs = pst.executeQuery();
	            if (rs.next()) {
	                status = true;
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return status;
}
		public static Event eventLogin(String email, String password) {
		    Event b = null;

		    try {
		        Connection conn = DBConnection.createConnection();
		        PreparedStatement ps = conn.prepareStatement(
		            "SELECT * FROM event WHERE email=? AND password=?"
		        );
		        ps.setString(1, email);
		        ps.setString(2, password);

		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            b = new Event();
		            b.setEid(rs.getInt("eid"));
		            b.setImage(rs.getString("image"));
		            b.setName(rs.getString("name"));
		            b.setAddress(rs.getString("address"));
		            b.setEmail(rs.getString("email"));
		            b.setPassword(rs.getString("password"));
		            b.setContact(rs.getLong("contact")); 
		            b.setCategory(rs.getString("category"));
		            
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return b;	
		}
     public static void updateEventProfile(Event b) {
    	 try {
			Connection conn=DBConnection.createConnection();
			String sql="update event set image=?,name=?,address=?,email=?,contact=?,category=? where eid=?";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setString(1,b.getImage());
			pst.setString(2,b.getName());
			pst.setString(3,b.getAddress());
			pst.setString(4,b.getEmail());
			pst.setLong(5,b.getContact());
			pst.setString(6,b.getCategory());
            pst.setInt(7,b.getEid());
			pst.executeUpdate();
			System.out.println("profile updated");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
     }
     public static boolean checkOldPassword(String email, String op) {
  		boolean flag = false;
  		try {
  			Connection conn = DBConnection.createConnection();
  			String sql = "select * from event where email=? and password=?";
  			PreparedStatement pst = conn.prepareStatement(sql);
  			pst.setString(1, email);
  			pst.setString(2, op);
  			ResultSet rs = pst.executeQuery();
  			if (rs.next()) {
  				flag = true;
  			}
  		} catch (Exception e) {
  			e.printStackTrace();
  		}
  		return flag;
  	}
       public static void updatepassword(String email,String np){
    	   try {
			Connection conn=DBConnection.createConnection();
			String sql="update event set password=? where email=?";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setString(1,np);
			pst.setString(2,email);
			pst.executeUpdate();
			System.out.println("password is updated");
		} catch (Exception e) {
			e.printStackTrace();
		}
       }
    	   public static List<Event> getAllEvents() {
    			List<Event> list = new ArrayList<Event>();
    			try {
    				Connection conn = DBConnection.createConnection();
    				String sql = "select * from event";
    				PreparedStatement pst = conn.prepareStatement(sql);
    				ResultSet rs = pst.executeQuery();
    				while (rs.next()) {
    					Event b = new Event();
    					b.setEid(rs.getInt("eid"));
    					b.setImage(rs.getString("image"));
    					b.setName(rs.getString("name"));
    					b.setAddress(rs.getString("address"));
    					b.setContact(rs.getLong("contact"));
    					b.setCategory(rs.getString("category"));
    					list.add(b);
    				}
    			} catch (Exception e) {
    				e.printStackTrace();
    			}
    			return list;
    		}
    		public static Event getEventById(int eid) {
    			Event b = null;
    			try {
    				Connection conn = DBConnection.createConnection();
    				String sql = "select * from event where eid = ?";
    				PreparedStatement pst = conn.prepareStatement(sql);
    				pst.setInt(1, eid);
    				ResultSet rs = pst.executeQuery();
    				if (rs.next()) {
    					b = new Event();
    					b.setEid(rs.getInt("eid"));
    					b.setImage(rs.getString("image"));
    					b.setName(rs.getString("name"));
    					b.setAddress(rs.getString("address"));
    					b.setEmail(rs.getString("email")); 
    					b.setContact(rs.getLong("contact"));
    				    b.setCategory(rs.getString("category"));
    				}
    			} catch (Exception e) {
    				e.printStackTrace();
    			}
    			return b;
     }
    		public static List<Event> getEventsByCategory(String category) {
    		    List<Event> list = new ArrayList<>();
    		    try {
    		        Connection conn = DBConnection.createConnection();

    		        String sql =
    		        "SELECT * FROM event WHERE LOWER(TRIM(category)) = LOWER(TRIM(?))";

    		        PreparedStatement pst = conn.prepareStatement(sql);
    		        pst.setString(1, category);

    		        ResultSet rs = pst.executeQuery();
    		        while (rs.next()) {
    		            Event b = new Event();
    		            b.setEid(rs.getInt("eid"));
    		            b.setName(rs.getString("name"));
    		            b.setImage(rs.getString("image"));
    		            b.setAddress(rs.getString("address"));
    		            b.setEmail(rs.getString("email"));
    		            b.setContact(rs.getLong("contact"));
    		            b.setCategory(rs.getString("category"));
    		            list.add(b);
    		        }
    		    } catch (Exception e) {
    		        e.printStackTrace();
    		    }
    		    return list;
    		}


    		public static boolean isSlotAvailable(int eid, java.sql.Date date) {
    		    boolean available = true;
    		    try {
    		        Connection conn = DBConnection.createConnection();
    		        String sql = "select * from appointment where eid=? and date=? and status='pending'";
    		        PreparedStatement pst = conn.prepareStatement(sql);
    		        pst.setInt(1, eid);
    		        pst.setDate(2, date);
    		        ResultSet rs = pst.executeQuery();
    		        if(rs.next()) { // already booked
    		            available = false;
    		        }
    		    } catch(Exception e) {
    		        e.printStackTrace();
    		    }
    		    return available;
}
    		public static boolean EditEvent(Event b) {
    		    boolean flag = false;
    		    try {
    		        Connection conn = DBConnection.createConnection();
    		        String sql = "UPDATE event SET image=?, name=?, address=?, email=?, contact=?, category=? WHERE eid=?";
    		        PreparedStatement pst = conn.prepareStatement(sql);
    		        pst.setString(1, b.getImage());
    		        pst.setString(2, b.getName());
    		        pst.setString(3, b.getAddress());
    		        pst.setString(4, b.getEmail());
    		        pst.setLong(5, b.getContact());
    		        pst.setString(6, b.getCategory());
    		        pst.setInt(7, b.getEid());

    		        int i = pst.executeUpdate();
    		        if (i > 0) {
    		            flag = true;
    		            System.out.println(" Event Edit Successfully");
    		        }
    		    } catch (Exception e) {
    		        e.printStackTrace();
    		    }
    		    return flag;
    		}

    		public static boolean deleteEvent(int eid) {
    		    boolean flag = false;
    		    try {
    		        Connection conn = DBConnection.createConnection();
    		        String sql = "DELETE FROM event WHERE eid=?";
    		        PreparedStatement pst = conn.prepareStatement(sql);
    		        pst.setInt(1, eid);
    		        int i = pst.executeUpdate();
    		        if (i > 0) {
    		            flag = true;
    		            System.out.println("🗑️ Event Deleted Successfully");
    		        }
    		    } catch (Exception e) {
    		        e.printStackTrace();
    		    }
    		    return flag;
    		}
}
