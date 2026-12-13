package com.jdbc;

import com.jdbc.BookModel.Book;

public interface BookInterface {
       public String AddBook(Book v);
       public String getBookById(int bookId);
       public void getAllBooks();
       public String updateBookById(Book v, int bookId);
       public String deleteBookById(int bookId);	
	
}
