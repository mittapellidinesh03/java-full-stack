package com.jdbc;

import com.jdbc.BookModel.Book;

public class BookController {

	public static void main(String[] args) {
     BookDAO vd=new BookDAO();
     Book v=new Book();
     v.setBookId(2);
     v.setBookTitle("INTELLIGENCE");
     v.setAuthor("M.HARSHA");
     v.setPrice(500);
      vd.AddBook(v);
     vd.getBookById(2);
	 vd.updateBookById(v, 2);
     vd.deleteBookById(2);
     vd.getAllBooks();
	}

}
