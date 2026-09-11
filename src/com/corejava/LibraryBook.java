package com.corejava;

public class LibraryBook {
	int bookId;
	String bookName;
	String Author;
	int copies;
	String libraryName;
	String librarian;
	int 	bookIssue;

	void displaybookdetails() {
		System.out.println(bookId);
		System.out.println(bookName);
		System.out.println(Author);
		System.out.println(copies);
	}

	void displaylibrarydetails() {
		System.out.println(libraryName);
		System.out.println(librarian);
	}

	void change() {
		librarian = "sanjay";
	}

	public static void main(String[] args) {
		LibraryBook l1 = new LibraryBook();
		LibraryBook l2 = new LibraryBook();

		l1.bookId = 100;
		l1.bookName = "ramayanam";
		l1.Author = "valmiki";
		l1.copies = 500;
		l1.libraryName = "prajanidhi";
		l1.librarian = "Krupakar";

		l1.displaybookdetails();
		l1.displaylibrarydetails();
		l2.bookId = 100;
		l2.bookName = "ramayanam";
		l2.Author = "valmiki";
		l2.copies = 500;
		l2.libraryName = "prajanidhi";
		l2.librarian = "Krupakar";
		l2.change();
		l2.displaybookdetails();
		l2.displaylibrarydetails();

	}

}
