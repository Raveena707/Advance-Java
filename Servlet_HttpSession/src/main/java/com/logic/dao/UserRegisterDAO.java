package com.logic.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Savepoint;

import com.logic.bean.CustomerBean;
import com.logic.bean.UserBean;
import com.logic.connection.DBConnection;

public class UserRegisterDAO {
	
	public static final String UserRegister="insert into userdetail values(?,?,?,?,?,?)";
	public static final String custRegister="insert into customer values(?,?,?)";
	
	public int addUser(UserBean ub,CustomerBean cb) {
		int k=0;
		try (
			Connection con=DBConnection.getConnection();
			PreparedStatement p1=con.prepareStatement(UserRegister); 
			PreparedStatement p2=con.prepareStatement(custRegister)){
			
			con.setAutoCommit(false);
			 Savepoint sp=con.setSavepoint();
			 
			 p1.setInt(1,ub.getId());
			 p1.setString(2,ub.getFname());
			 p1.setString(3,ub.getLname());
			 p1.setString(4,ub.getMid());
			 p1.setString(5,ub.getAddr());
			 p1.setString(6,ub.getPhone());
			 
	
			 p2.setString(1,cb.getUname());
			 p2.setString(2,cb.getPass());
			 p2.setInt(3,cb.getId());
			
			 
			 int p=p1.executeUpdate();
			 int q=p2.executeUpdate();
			 if(p>0 && q>0) {
				 con.commit();
				 k=1;
			 }
			 else {
				 con.rollback(sp);
			 }
		}
		
		catch(Exception e) {
			
	e.printStackTrace();
		
		}
		return k;
		
	}
	
	

}
