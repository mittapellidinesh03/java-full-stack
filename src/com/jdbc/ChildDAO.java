package com.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ChildDAO implements ChildDAOInterface {
	Connection con = null;
	String status = "fail";

	public String InsertChild(Child c) {
		try {
			con = DBConnection.getConnection();
		
			PreparedStatement ps = con.prepareStatement("insert into child values(?,?,?)");
			
			ps.setInt(1, c.getChildNo());
			ps.setString(2, c.getChildName());
			ps.setInt(3,c.getMarks());

			int n = ps.executeUpdate();
			if (n > 0) {
				status = "success";
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	public void getAllChilds() {
		try {
			con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from child");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getInt(3));
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	@Override
	public String deleteChildById(int childNo) {
		try {
			con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("delete from child where childNo=?");
			ps.setInt(1, childNo);
			int n = ps.executeUpdate();
			if (n > 0) {
				status = "success";
			}
//	            	  ResultSet rs=ps.executeQuery();
//	            	  while(rs.next()) {
//	            		  System.out.println(rs.getInt(1)+":"+rs.getString(2)+":"+rs.getInt(3));
//	            	  }
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	public String getChildById(int childNo) {
		try {
			con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from child where childNo=?");
			ps.setInt(1, childNo);
//			if (n > 0) {
//				status = "success";
//			}
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getInt(3));
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	public String UpdateChildById(int childNo, Child c) {
		try {
			con = DBConnection.getConnection();
			String s = this.getChildById(childNo);
			if (s.equals("success")) {
				PreparedStatement ps = con.prepareStatement("update child set ChildName=? and Marks=? where childNo=?");
				ps.setString(1, c.getChildName());
				ps.setInt(3, c.getMarks());
				ps.setInt(3, childNo);
				ResultSet rs = ps.executeQuery();
				int count = 0;
				while (rs.next()) {
					count++;
				}
				if (count > 0)
					status = "success";
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override
	public String InsertChildProcedure() {
		try {
			con = DBConnection.getConnection();
			CallableStatement cs = con.prepareCall("{call childProcedure(?,?,?)}");
			cs.setInt(1, 9);
			cs.setString(2, "ram");
			cs.setInt(3, 100);
			cs.execute();
			cs.close();
			System.out.println("inserted successfully");
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override
	public void ReadChildsProcedure() {
		try {
			con = DBConnection.getConnection();
			CallableStatement cs = con.prepareCall("{call ReadAllChilds()}");
			ResultSet rs = cs.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getInt(3));
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}
