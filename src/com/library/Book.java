package com.library;

public class Book {
	private int BookId;
	private String BookName;
	private String Author;
	private double price;
	private int year;

	public Book() {

	}
    public void displayBookDetails() {
    	System.out.println("Book[BookId="+BookId+","+"BookName="+BookName+","+"Author="+Author+","+"price="+price+","+"year="+year+"]");
    }
	public Book(int BookId, String BookName, String Author, double price, int year) {
		this.BookId = BookId;
		this.BookName = BookName;
		this.Author = Author;
		this.price = price;
		this.year = year;
	}
	public int getBookId() {
		return BookId;
	}
	public void setBookId(int bookId) {
		BookId = bookId;
	}
	public String getBookName() {
		return BookName;
	}
	public void setBookName(String bookName) {
		BookName = bookName;
	}
	public String getAuthor() {
		return Author;
	}
	public void setAuthor(String author) {
		Author = author;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	
}
