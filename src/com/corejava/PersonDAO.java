package com.corejava;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class PersonDAO {

	public static void main(String[] args) {
    
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/dinesh","root","root");
			 Statement st = con.createStatement();// sql injection is occurs
			 //int n=st.executeUpdate("insert into child values(3,'tharun',95)");// DML so excecuteupdate it returns int  
//		if(n>0) {
//			System.out.println(n+": row(s) affected");
//		} else {
//			System.out.println("something went wrong");
//		}
			 ResultSet rs=st.executeQuery("select * from child where childNo=2 and Marks=99");//DQL so executequery it returns ResultSet
			while(rs.next()) {
				System.out.println(rs.getInt(1)+":"+rs.getString(2)+":"+rs.getInt(3));
			}
			 con.close();
		} 
		catch(Exception e) {
			System.out.println(e);
		}
	}

}
