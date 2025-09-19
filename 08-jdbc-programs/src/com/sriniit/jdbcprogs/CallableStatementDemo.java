package com.sriniit.jdbcprogs;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CallableStatementDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String DB_URL="jdbc:mysql://localhost:3306/users";
		 String DB_USERNAME="root";
		 String DB_PASSWORD="Password@123";		 
		 
		 try {			
				Connection con=DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);				
				CallableStatement cstmt=con.prepareCall("call GetEmployeesByDept('HR')");				
				boolean rs=cstmt.execute();
				
				if (rs) {
					ResultSet result=cstmt.getResultSet();				
				
				while(result.next()){
					
					int empId=result.getInt("ID");					
					String name=result.getString("name");
					double sal=result.getDouble("salary");
					
					System.out.println("emp id ="+ empId+"  emp name= "+name+"  emp salary="+sal);
					
				}
					result.close();
				}
				
		 }catch (SQLException e) {
			 e.printStackTrace();
			// TODO: handle exception
		}

	}

}
