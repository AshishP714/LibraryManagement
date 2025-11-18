package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookDao {

	public void insertData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "Ashish@15");
		PreparedStatement st = con.prepareStatement(
				"insert into Books(id, book_name, author_name)values(3,'Kosla','balchandra nambde')");
		st.executeUpdate();
		System.out.println("Data inserted successfully....");
	}

	public void updateData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "Ashish@15");
		PreparedStatement st = con.prepareStatement("update Books set author_name='Sane guruji' WHERE id = 1;");
		int affect = st.executeUpdate();

		if (affect > 0) {
			System.out.println("Data updated successfully....");
		} else {
			System.out.println("Data not updated...");
		}
	}

	public void deleteData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "Ashish@15");
		PreparedStatement st = con.prepareStatement("delete from Books where id = 1;");
		int affect = st.executeUpdate();

		if (affect > 0) {
			System.out.println("Data deleted successfully....");
		} else {
			System.out.println("Data not deleted...");
		}
	}
	
	public void printData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "Ashish@15");
		PreparedStatement st = con.prepareStatement("select * from Books");
		ResultSet rs = st.executeQuery();

		while(rs.next()) {
			
			int id = rs.getInt("id");
			String book_Name = rs.getString("book_Name");
			String author_Name = rs.getString("author_Name");
			
			System.out.println("Id : "+id+" Book name : "+book_Name+" Author name : "+author_Name);
		}
		System.out.println("================================================");
	}
}
