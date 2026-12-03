package com.library;

import java.util.ArrayList;
import java.util.List;

public class LibraryServiceImpl implements LibraryService {

	List<Book> books = new ArrayList<>();

	@Override
	public void createBook(Book book) {
		books.add(book);
		System.out.println("Book created successfully");

	}

	public void updateBook(Book book) {
		for (Book b : books) {
			if (b.getBookId() == book.getBookId()) {
				b.setBookName(book.getBookName());
				b.setAuthorName(book.getAuthorName());
				b.setPrice(book.getPrice());
				b.setYear(book.getYear());

				System.out.println("Book Updated Successfully");
				return;
			}
		}

		System.out.println("Book not found");
	}

	@Override
	public void deleteBook(int bookId) {

		Book book = findByBookId(bookId);

		if (book == null) {
			System.out.println("Book not found!");
			return;
		}

		books.remove(book);
		System.out.println("Book deleted successfully!");
	}

	@Override
	public Book findByBookId(int bookId) {

		for (Book book : books) {

			if (book.getBookId() == bookId) {
				return book;
			}
		}

		return null;
	}

	@Override
	public List<Book> displayAllBooks() {

		return new ArrayList<>(books);
	}

}
