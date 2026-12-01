package com.library;

public class LibraryServiceImpl implements LibraryService {

	Book[] b = new Book[5];
	int count = 0;

	@Override
	public void createBook(Book book) {
		if (count < b.length) {
			b[count] = book;
			count++;
			System.out.println("Book Added Successfully");
		} else {
			System.out.println("library is full please go for Another!!");
			return;
		}
	}

	@Override
	public void updateBookById(int BookId, String BookName, String Author, double price, int year) {
		System.out.println("request for updating book!!");
		for (int i = 0; i < count; i++) {
			if (BookId == b[i].getBookId()) {
				Book book = b[i];
				book.setBookName(BookName);
				book.setAuthor(Author);
				book.setPrice(price);
				book.setYear(year);
				System.out.println("Book Updated Successfully");
				return;
			}
		}
	}

	@Override
	public void getBookById(int BookId) {
		System.out.println("===========================================================");
		System.out.println("Request for finding book by id");
		boolean flag = false;
		for (int i = 0; i < count; i++) {
			if (BookId == b[i].getBookId()) {
				b[i].displayBookDetails();
				flag = true;
				return;
			}
		}
		if (!flag) {
			System.out.println("Book not found please enter valid Id");
		}
		System.out.println("===========================================================");
	}

	@Override
	public void DeleteBookById(int BookId) {
		System.out.println("===========================================================");
		System.out.println("Request for delete book by id");
		for (int i = 0; i < count; i++) {
			if (BookId == b[i].getBookId()) {
				for (int j = i; j < count-1; j++) {
					b[j]=b[j+1];
				}
				b[count-1]=null;
				count--;
				return;
			}
		}
		System.out.println("===========================================================");
	}

	@Override
	public void GetAllBooks() {
		System.out.println("===========================================================");
		System.out.println("Request for Display All Books");
		for (int i = 0; i < count; i++) {
			Book book = b[i];
			book.displayBookDetails();
		}
		System.out.println("===========================================================");
	}

}
