package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.jdbc.AtmModel.ATM;

public class ATMDao implements ATMInterface {
	Connection con = null;
	String status = "fail";

	@Override
	public String CreateAccount(ATM a) {
		try {
			con = ATMConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into ATM values(?,?,?,?)");
			ps.setInt(1, a.getAccountNo());
			ps.setString(2, a.getAccountHolder());
			ps.setInt(3, a.getPin());
			ps.setDouble(4, a.getBalance());
			int n = ps.executeUpdate();
			if (n > 0) {
				status = "success";
				System.out.println(n + " row(s) affected");
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override
	public void GetAllAccounts() {
		con = ATMConnection.getConnection();
		try {
			PreparedStatement ps = con.prepareStatement("select * from ATM");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				status = "success";
				System.out.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getInt(3) + ":" + rs.getDouble(4));
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	@Override
	public String GetByAccountNo(int AccountNo) {
		con = ATMConnection.getConnection();
		try {
			PreparedStatement ps = con.prepareStatement("select * from ATM where AccountNo=?");
			ps.setInt(1, AccountNo);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				status = "success";
				System.out.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getInt(3) + ":" + rs.getDouble(4));
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override
	public String UpdateByAccountNo(int AccountNo, ATM a) {

		String s = this.GetByAccountNo(AccountNo);
		if (s.equals("success")) {
			con = ATMConnection.getConnection();
			try {
				PreparedStatement ps = con
						.prepareStatement("update ATM set AccountHolder=?,Balance=? where AccountNo=?");
				ps.setString(1, a.getAccountHolder());
				ps.setDouble(2, a.getBalance());
				ps.setInt(3, AccountNo);
				int n = ps.executeUpdate();
				if (n > 0) {
					status = "success";
					System.out.println("Updated Successfully..");
				}
			} catch (Exception e) {
				System.out.println(e);
			}
		}
		return status;
	}

	@Override
	public String DeleteByAccountNo(int AccountNo) {
		con = ATMConnection.getConnection();
		try {
			PreparedStatement ps = con.prepareStatement("delete from ATM where AccountNo=?");
			ps.setInt(1, AccountNo);
			int n = ps.executeUpdate();
//			ResultSet rs = ps.executeQuery();
//			while (rs.next()) {
//				status = "success";
//				System.out.println(rs.getInt(1)+":"+rs.getString(2)+":"+rs.getInt(3)+":"+rs.getDouble(4));
//			}
			if (n > 0) {
				status = "success";
				System.out.println("deleted successfully");
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

}
