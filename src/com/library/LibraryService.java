package com.library;

public interface LibraryService {
	public void createBook(Book book);

	public void updateBookById(int BookId, String BookName, String Author, double price, int year);

	public void getBookById(int BookId);

	public void DeleteBookById(int BookId);

	public void GetAllBooks();
}
