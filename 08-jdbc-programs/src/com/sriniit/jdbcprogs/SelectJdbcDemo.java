package com.sriniit.jdbcprogs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectJdbcDemo {
	
	
	
	private static final String DB_URL="jdbc:mysql://localhost:3306/users";
	private static final String DB_USERNAME="root";
	private static final String DB_PASSWORD="Password@123";
	private static final String SELECT_SQL = "select BOOK_ID,BOOK_NAME,BOOK_PRICE from BOOKS";


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		try {		
			
			Connection con=DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);			
			
			Statement st=con.createStatement();			
			
			ResultSet rs=st.executeQuery(SELECT_SQL);
			
			System.out.println("**************Book details**************************");
			
			while (rs.next()) {
				int id=rs.getInt("BOOK_ID");
				String name=rs.getString("BOOK_NAME");
				double price=rs.getDouble("BOOK_PRICE");
				
				System.out.println("Book id="+id+"  Book Name="+name  +"  Book price="+price);
				
			}
			
	}
		
		catch (SQLException e) {
			e.printStackTrace();
		}
		catch (Exception e) {
		}
	}

}
