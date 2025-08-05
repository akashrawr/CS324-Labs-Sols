package CS324.data_access_layer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import CS324.business_layer.*;

public class DAcustomer {
	private Access_JDBC db;
	public DAcustomer(){
		db = new Access_JDBC();
	}

	public void add(BLcustomer cus) throws Exception{
		String sql = "";
		//try{
		db.connect();
		Statement s = db.getConnect().createStatement();
		sql = sql + "INSERT INTO customer(id, lname, fname) ";
		sql = sql + "VALUES (" + cus.getCusId()+",'"+cus.getLName() + "','" + cus.getFName()+ "')";
		s.execute(sql);
		db.disconnect();
		//}
		//catch (Exception e) {
		//System.err.println("Error: " + e);
		//}
	}

	public void delete(BLcustomer cus){
		String sql = "";
		try{
			db.connect();
			Statement s = db.getConnect().createStatement();
			sql = sql + "DELETE FROM customer ";
			sql = sql + "WHERE id = " + cus.getCusId()+"";
			s.executeUpdate(sql);
			db.disconnect();
		}
		catch (Exception e) {
			System.err.println("Error: " + e);
		}
	}
	public void update(BLcustomer cus) throws Exception {
	    String sql = "";
	    try {
	        db.connect();
	        Statement s = db.getConnect().createStatement();
	        sql = "UPDATE customer SET lname='" + cus.getLName() + "', fname='" + cus.getFName() + "' WHERE id=" + cus.getCusId();
	        s.executeUpdate(sql);
	        db.disconnect();
	    }
	    catch (Exception e) {
	        System.err.println("Error: " + e);
	        throw e;
	    }
	}
	public List<BLcustomer> getAllCustomers() throws Exception {
	    List<BLcustomer> customers = new ArrayList<>();
	    try {
	        db.connect();
	        Statement s = db.getConnect().createStatement();
	        ResultSet rs = s.executeQuery("SELECT id, lname, fname FROM customer");
	        while (rs.next()) {
	            BLcustomer customer = new BLcustomer();
	            customer.setCusId(rs.getString("id"));
	            customer.setLName(rs.getString("lname"));
	            customer.setFName(rs.getString("fname"));
	            customers.add(customer);
	        }
	        rs.close();
	        db.disconnect();
	    } catch (Exception e) {
	        System.err.println("Error retrieving customers: " + e);
	        throw e;
	    }
	    return customers;
	}
}