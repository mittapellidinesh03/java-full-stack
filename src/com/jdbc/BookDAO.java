package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.jdbc.BookModel.Book;

public class BookDAO implements BookInterface {
	String status = "fail";
	Connection con = null;

	@Override
	public String AddBook(Book v) {
		con = BookConnection.getConnection();
		try {
			PreparedStatement ps = con.prepareStatement("insert into BookDetails values(?,?,?,?)");
			ps.setInt(1, v.getBookId());
			ps.setString(2, v.getBookTitle());
			ps.setString(3, v.getAuthor());
			ps.setDouble(4, v.getPrice());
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
	public String getBookById(int bookId) {
		con = BookConnection.getConnection();
		try {
			PreparedStatement ps = con.prepareStatement("select * from BookDetails where bookId=?");
			ps.setInt(1, bookId);

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				status = "success";
				System.out
						.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getString(3) + ":" + rs.getDouble(4));
			}
		} catch (Exception e) {
			System.out.println(e);

		}
		return status;
	}

	@Override
	public void getAllBooks() {
		con = BookConnection.getConnection();
		try {
			PreparedStatement ps = con.prepareStatement("select * from BookDetails");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				status = "success";
				System.out
						.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getString(3) + ":" + rs.getDouble(4));
			}
		} catch (Exception e) {
			System.out.println(e);

		}
	}

	@Override
	public String updateBookById(Book v, int bookId) {
		con = BookConnection.getConnection();
		String s = getBookById(bookId);
		if (s.equals("success")) {
			try {
				PreparedStatement ps = con.prepareStatement("update BookDetails set Author=?,bookTitle=? where bookId=?");
				ps.setString(1, v.getAuthor());
				ps.setString(2,v.getBookTitle());
				ps.setInt(3, bookId);
				int n = ps.executeUpdate();
				if (n > 0) {
					status = "success";
					System.out.println("updated Successfully");
				}
			} catch (Exception e) {
				System.out.println(e);

			}
		}
		return status;

	}

	@Override
	public String deleteBookById(int bookId) {
		con = BookConnection.getConnection();
		try {
			PreparedStatement ps = con.prepareStatement("delete from BookDetails where bookId=?");
			ps.setInt(1, bookId);

			int n= ps.executeUpdate();
			if (n > 0) {
				status = "success";
				System.out.println("Deleted Successfully");
			}
		} catch (Exception e) {
			System.out.println(e);

		}
		return status;
	}
}