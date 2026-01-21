package dao;

import java.sql.Connection; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import connection.DBConnection;
import model.Appointment;

public class AppointmentDao {
	public static void bookApp(Appointment a) {
		try {
			Connection conn = DBConnection.createConnection();
			String sql = "insert into appointment(eid,cid,image,ename,ecategory,eaddress,cname,status,email,date,ccontact) values(?,?,?,?,?,?,?,?,?,?,?)";
			PreparedStatement pst = conn.prepareStatement(sql);
			pst.setInt(1, a.getEid());
			pst.setInt(2, a.getCid());
			pst.setString(3, a.getImage());
			pst.setString(4, a.getEname());
			pst.setString(5, a.getEcategory());
			pst.setString(6, a.getEaddress());
			pst.setString(7, a.getCname());
			pst.setString(8, a.getStatus());
			pst.setString(9,a.getEmail());
			pst.setDate(10, a.getDate());
			pst.setLong(11, a.getCcontact());
			pst.executeUpdate();
			System.out.println("booked");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
		public static List<Appointment> getPendingAppointmentsBycid(int cid) {
			List<Appointment> list = new ArrayList<Appointment>();
			try {
				Connection conn = DBConnection.createConnection();
				String sql = "select * from appointment where cid=? and status='pending'";
				PreparedStatement pst = conn.prepareStatement(sql);
				pst.setInt(1, cid);
				ResultSet rs = pst.executeQuery();
				while (rs.next()) {
					Appointment a = new Appointment();
					a.setAid(rs.getInt("aid"));
					a.setCid(rs.getInt("cid"));
					a.setEid(rs.getInt("eid"));
					a.setImage(rs.getString("image"));
					a.setEname(rs.getString("ename"));
					a.setEcategory(rs.getString("ecategory"));
					a.setEaddress(rs.getString("eaddress"));
					a.setCname(rs.getString("cname"));
					a.setStatus(rs.getString("status"));
					a.setDate(rs.getDate("date"));
					a.setCcontact(rs.getLong("ccontact"));
					list.add(a);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return list;
		}
		
		public static List<Appointment> getPendingAppointmentsByEid(int eid) {
			List<Appointment> list = new ArrayList<Appointment>();
			try {
				Connection conn = DBConnection.createConnection();
				String sql = "select * from appointment where eid=? and status='pending'";
				PreparedStatement pst = conn.prepareStatement(sql);
				pst.setInt(1, eid);
				ResultSet rs = pst.executeQuery();
				while (rs.next()) {
					Appointment a = new Appointment();
					a.setAid(rs.getInt("aid"));
					a.setCid(rs.getInt("cid"));
					a.setEid(rs.getInt("eid"));
					a.setImage(rs.getString("image"));
					a.setEname(rs.getString("ename"));
					a.setEcategory(rs.getString("ecategory"));
					a.setEaddress(rs.getString("eaddress"));
					a.setCname(rs.getString("cname"));
					a.setStatus(rs.getString("status"));
					a.setDate(rs.getDate("date"));
					a.setCcontact(rs.getLong("ccontact"));
					list.add(a);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			return list;
		}
		public static Appointment getAppointmentByAid(int aid) {
		    Appointment a = null;
		    try {
		        Connection conn = DBConnection.createConnection();
		        String sql = "SELECT * FROM appointment WHERE aid=?";
		        PreparedStatement pst = conn.prepareStatement(sql);
		        pst.setInt(1, aid);
		        ResultSet rs = pst.executeQuery();
		        if (rs.next()) {
		        	a = new Appointment();
		        	a.setAid(rs.getInt("aid"));
					a.setCid(rs.getInt("cid"));
					a.setEid(rs.getInt("eid"));
					a.setImage(rs.getString("image"));
					a.setEname(rs.getString("ename"));
					a.setEcategory(rs.getString("ecategory"));
					a.setEaddress(rs.getString("eaddress"));
					a.setCname(rs.getString("cname"));
					a.setStatus(rs.getString("status"));
					a.setEmail(rs.getString("email"));
					a.setDate(rs.getDate("date"));
					a.setCcontact(rs.getLong("ccontact"));
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return a;
		}

		public static void deleteAppByAid(int aid) {
			try {
				Connection conn = DBConnection.createConnection();
				String sql = "delete from appointment where aid=?";
				PreparedStatement pst = conn.prepareStatement(sql);
				pst.setInt(1, aid);
				pst.executeUpdate();
				System.out.println("cancelled");
			} catch (Exception e) {
				e.printStackTrace();
			}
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
			        if(rs.next()) { 
			            available = false;
			        }
			    } catch(Exception e) {
			        e.printStackTrace();
			    }
			    return available;
			
		}
			public static List<Appointment> getAllappointments() {
				List<Appointment> list = new ArrayList<Appointment>();
				try {
					Connection conn = DBConnection.createConnection();
					String sql = "select * from appointment";
					PreparedStatement pst = conn.prepareStatement(sql);
					ResultSet rs = pst.executeQuery();
					while (rs.next()) {
					 Appointment a = new Appointment();
					    a.setAid(rs.getInt("aid"));
						a.setEid(rs.getInt("eid"));
						a.setCid(rs.getInt("cid"));
						a.setImage(rs.getString("image"));
						a.setEname(rs.getString("ename"));
						a.setEcategory(rs.getString("ecategory"));
						a.setEaddress(rs.getString("eaddress"));
						a.setCname(rs.getString("cname"));
						a.setStatus(rs.getString("status"));
						a.setEmail(rs.getString("email"));
						a.setDate(rs.getDate("date"));
						a.setCcontact(rs.getLong("ccontact"));
						list.add(a);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				return list;
			}
			 public static boolean updateStatusByAid(int aid, String status) {
			        boolean flag = false;
			        try {
			            Connection conn = DBConnection.createConnection();
			            String sql = "UPDATE appointment SET status=? WHERE aid=?";
			            PreparedStatement pst = conn.prepareStatement(sql);
			            pst.setString(1, status);
			            pst.setInt(2, aid);
			            int i = pst.executeUpdate();
			            if (i > 0) {
			                flag = true;
			                System.out.println("Status updated to: " + status);
			            }
			        } catch (Exception e) {
			            e.printStackTrace();
			        }
			        return flag;
			    }
		
	}
