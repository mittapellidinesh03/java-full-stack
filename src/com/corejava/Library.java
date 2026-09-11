package com.corejava;

public class Library {
	int bookId;
	String bookName;
	String Author;
	int copies = 0;
	static String libraryName = "Teja";
	static String librarian = "sanjay";

	static void displayLibraryDetails() {
		System.out.println("Library:" + libraryName);
		System.out.println("Librarian:" + librarian);

	}

	void display() {
		System.out.println("bookId:" + bookId);
		System.out.println("bookName:" + bookName);
		System.out.println("Author:" + Author);
		System.out.println("copies:" + copies);
	}

	void change() {
		librarian = "Krupakar";
		System.out.println("librarian:" + librarian);
	}

	void issuebook() {
		copies--;
	}

	public static void main(String[] args) {
		Library l1 = new Library();
		Library l2 = new Library();
		displayLibraryDetails();
		l1.bookId = 100;
		l1.bookName = "ramayanam";
		l1.Author = "valmiki";
		l1.copies = 500;

		l1.display();
		l2.bookId = 101;
		l2.bookName = "secret";
		l2.Author = "ram";
		l2.copies = 400;

		l2.display();

		l2.change();
		l1.issuebook();
		l2.issuebook();
		l1.display();
		l2.display();
	}

}
