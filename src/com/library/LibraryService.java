package com.library;

import java.util.List;

public interface LibraryService {
	void createBook(Book book);

	void updateBook(Book book);

	void deleteBook(int bookId);

	Book findByBookId(int bookId);

	List<Book> displayAllBooks();
}
