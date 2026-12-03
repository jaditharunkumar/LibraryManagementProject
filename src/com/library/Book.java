package com.library;

public class Book {

	private int bookId;
	private String bookName;
	private String authorName;
	private double price;
	private int year;

	public Book(int bookId, String bookName, String authorName, double price, int year) {
		this.bookId = bookId;
		this.bookName = bookName;
		this.authorName = authorName;
		this.price = price;
		this.year = year;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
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

	@Override
	public String toString() {
		return "Book ID : " + bookId + "Book Name : " + bookName + "Author Name : " + authorName + "Book Price : "
				+ price + "Published Year : " + year;

	}

}
