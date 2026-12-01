package com.library;

import java.util.Scanner;

public class LibraryManagement {

	public static void main(String[] args) {
		System.out.println("Start Using Our app");

		LibraryServiceImpl ls = new LibraryServiceImpl();
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		while (flag) {
			System.out.println("1.create Book");
			System.out.println("2.update Book");
			System.out.println("3.Get Book by Id");
			System.out.println("4.Delete book By Id");
			System.out.println("5.getAllBooks");
			System.out.println("6.EXIT");
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				System.out.println("Enter a bookId");
				int bookId = sc.nextInt();
				System.out.println("Enter a BookName");
				String BookName = sc.next();
				System.out.println("Enter a Author");
				String Author = sc.next();
				System.out.println("Enter the price");
				double price = sc.nextDouble();
				System.out.println("enter the year");
				int year = sc.nextInt();
				Book bo = new Book(bookId, BookName, Author, price, year);
				ls.createBook(bo);
				break;
			}
			case 2: {
				System.out.println("Enter a bookId");
				int bookId = sc.nextInt();
				System.out.println("Enter a BookName");
				sc.next();
				String BookName = sc.next();
				System.out.println("Enter a Author");
				String Author = sc.next();
				System.out.println("Enter the price");
				double price = sc.nextDouble();
				System.out.println("enter the year");
				int year = sc.nextInt();
				ls.updateBookById(bookId, BookName, Author, price, year);
				break;
			}
			case 3: {
				System.out.println("Enter a BookId to get Book ");
				int BookId = sc.nextInt();
				ls.getBookById(BookId);
				break;
			}
			case 4: {
				System.out.println("Enter a BookId to delete Book ");
				int BookId = sc.nextInt();
				ls.DeleteBookById(BookId);
				break;
			}
			case 5: {
				ls.GetAllBooks();
				break;
			}
			case 6: {
				System.out.println("Thanks for coming visit Again");
				flag = false;
			}
			default: {
				System.out.println("Invalid choice choose Again");
			 }
		 }
	 }
  }
}
