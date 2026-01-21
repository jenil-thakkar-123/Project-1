package dao;

import java.sql.Connection; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import connection.DBConnection;
import model.Customer;
import model.Event;

public class CustomerDao {

	public static void insertcustomer(Customer c) {
		try {
			Connection con=DBConnection.createConnection();
			String sql="insert into customer(name,address,email,password,contact) values(?,?,?,?,?)";
			PreparedStatement pst=con.prepareStatement(sql);
			pst.setString(1,c.getName());
			pst.setString(2,c.getAddress());
			pst.setString(3, c.getEmail());
			pst.setString(4, c.getPassword());
			pst.setLong(5, c.getContact());
			pst.executeUpdate();
			System.out.println("data inserted");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
		public static boolean isEmailExist(String email) {
	        boolean status = false;
	        try {
	            Connection conn = DBConnection.createConnection();
	            String sql = "SELECT * FROM customer WHERE email=?";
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
		public static Customer customerLogin(String email, String password) {
			Customer c = null;
			try {
				Connection conn = DBConnection.createConnection();
				String sql = "select * from customer where email=? and password=?";
				PreparedStatement pst = conn.prepareStatement(sql);
				pst.setString(1, email);
				pst.setString(2, password);
				ResultSet rs = pst.executeQuery();
				if (rs.next()) {
					c = new Customer();
					c.setCid(rs.getInt("cid"));
					c.setName(rs.getString("name"));
					c.setAddress(rs.getString("address"));
					c.setEmail(rs.getString("email"));
					c.setPassword(rs.getString("password"));
					c.setContact(rs.getLong("contact"));
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
			return c;
		}
		
		 public static boolean checkOldPassword(String email, String op) {
		  		boolean flag = false;
		  		try {
		  			Connection conn = DBConnection.createConnection();
		  			String sql = "select * from customer where email=? and password=?";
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
					String sql="update customer set password=? where email=?";
					PreparedStatement pst=conn.prepareStatement(sql);
					pst.setString(1,np);
					pst.setString(2,email);
					pst.executeUpdate();
					System.out.println("password is updated");
				} catch (Exception e) {
					e.printStackTrace();
				}
	     }
		 public static void updateCustomerProfile(Customer c) {
	    	 try {
				Connection conn=DBConnection.createConnection();
				String sql="update customer set name=?,address=?,email=?,contact=? where cid=?";
				PreparedStatement pst=conn.prepareStatement(sql);
				pst.setString(1,c.getName());
				pst.setString(2,c.getAddress());
				pst.setString(3,c.getEmail());
				pst.setLong(4,c.getContact());
	            pst.setInt(5,c.getCid());
				pst.executeUpdate();
				System.out.println("profile updated");
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		 }
		 public static List<Customer> getAllcustomers() {
				List<Customer> list = new ArrayList<Customer>();
				try {
					Connection conn = DBConnection.createConnection();
					String sql = "select * from customer";
					PreparedStatement pst = conn.prepareStatement(sql);
					ResultSet rs = pst.executeQuery();
					while (rs.next()) {
						Customer c = new Customer();
						c.setCid(rs.getInt("cid"));
						c.setName(rs.getString("name"));
						c.setAddress(rs.getString("address"));
						c.setEmail(rs.getString("email"));
						c.setContact(rs.getLong("contact"));
				        c.setPassword(rs.getString("password"));
						list.add(c);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				return list;
			}
			public static Customer getCustomerById(int cid) {
				Customer c = null;
				try {
					Connection conn = DBConnection.createConnection();
					String sql = "select * from customer where cid=?";
					PreparedStatement pst = conn.prepareStatement(sql);
					pst.setInt(1, cid);
					ResultSet rs = pst.executeQuery();
					if (rs.next()) {
						c = new Customer();
						c.setCid(rs.getInt("cid"));
						c.setName(rs.getString("name"));
						c.setContact(rs.getLong("contact"));
						c.setAddress(rs.getString("address"));
						c.setEmail(rs.getString("email"));
						c.setPassword(rs.getString("password"));
					}

				} catch (Exception e) {
					e.printStackTrace();
				}
				return c;
			}
}
