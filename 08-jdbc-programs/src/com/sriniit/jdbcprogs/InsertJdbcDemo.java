package com.sriniit.jdbcprogs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertJdbcDemo {
	
	private static final String DB_URL="jdbc:mysql://localhost:3306/users";
	private static final String DB_USERNAME="root";
	private static final String DB_PASSWORD="Password@123";
	private static final String INSERT_SQL = "INSERT INTO BOOKS VALUES(100, 'html', 3000),"
															+ "		(101, 'nodeJs', 5000),"
															+ "(102, 'java', 5000)";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		try {
			//step-1---Load the driver
			//Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step-2---Get the DB connection
			
			Connection con=DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
			
			//step-3---create statement
			
			Statement st=con.createStatement();
			
			//step-4---Execute the insert query
			
			int recordsInserted=st.executeUpdate(INSERT_SQL);
			
			System.out.println(recordsInserted+" Records inserted");
			
		} 
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		

	}

}
