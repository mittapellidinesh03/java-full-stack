package com.jdbc.BookModel;

public class Book{
private int bookId;
private String bookTitle;
private String Author;
private double price;
public int getBookId() {
	return bookId;
}
public void setBookId(int bookId) {
	this.bookId = bookId;
}
public String getBookTitle() {
	return bookTitle;
}
public void setBookTitle(String bookTitle) {
	this.bookTitle = bookTitle;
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
	
	public String toString() {
		return bookId+":"+bookTitle+":"+Author+":"+price;
	}
}
