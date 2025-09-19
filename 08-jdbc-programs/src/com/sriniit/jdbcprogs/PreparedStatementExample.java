package com.sriniit.jdbcprogs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedStatementExample {
	
	private static final String DB_URL="jdbc:mysql://localhost:3306/users";
	private static final String DB_USERNAME="root";
	private static final String DB_PASSWORD="Password@123";
	private static final String SELECT_SQL = "select BOOK_ID,BOOK_NAME,BOOK_PRICE from BOOKS where BOOK_PRICE>=?";
	private static final String INSERT_SQL = "INSERT INTO BOOKS VALUES(?, ?, ?)";
																	

	public static void main(String[] args) {
		
		selectBooks();
		System.out.println();
		//insertBooks();
	}
	
	
	public static void selectBooks() {		
		try {			
			Connection con=DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
			PreparedStatement pstmt=con.prepareStatement(SELECT_SQL);
			
			pstmt.setDouble(1, 1000);
			
			ResultSet rs=pstmt.executeQuery();
			
			while (rs.next()) {
				int id=rs.getInt("BOOK_ID");
				String name=rs.getString("BOOK_NAME");
				double price=rs.getDouble("BOOK_PRICE");
				
				System.out.println("Book id="+id+"  Book Name="+name  +"  Book price="+price);
				
			}
			
		}catch (SQLException e) {
			e.printStackTrace();
		}
	
	}



public static void insertBooks() {		
	try {			
		Connection con=DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
		PreparedStatement pstmt=con.prepareStatement(INSERT_SQL);
		
		pstmt.setInt(1, 103);
		pstmt.setString(2, "c++");
		pstmt.setDouble(3, 1500);
		
		int recordsInserted=pstmt.executeUpdate();
		System.out.println(recordsInserted+ " record inserted");
		
		
	}catch (SQLException e) {
		e.printStackTrace();
	}

}

}

