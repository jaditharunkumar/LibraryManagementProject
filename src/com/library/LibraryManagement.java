package com.library;

import java.util.List;
import java.util.Scanner;

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LibraryService libraryService =
                new LibraryServiceImpl();

        boolean flag = true;

        System.out.println("===== WELCOME TO LIBRARY MANAGEMENT SYSTEM =====");

        while (flag) {

            System.out.println("\n1. Create Book");
            System.out.println("2. Update Book");
            System.out.println("3. Delete Book");
            System.out.println("4. Find Book By ID");
            System.out.println("5. Display All Books");
            System.out.println("6. Exit");

            System.out.print("Choose any service (1-6): ");

            int choice = scanner.nextInt();

            switch (choice) {

                // Create Book
                case 1: {

                    System.out.print("Enter Book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Book Author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter Book Price: ");
                    double price = scanner.nextDouble();

                    System.out.print("Enter Book Year: ");
                    int year = scanner.nextInt();

                    Book book = new Book(
                            bookId, name, author, price, year
                    );

                    libraryService.createBook(book);

                    break;
                }

                // Update Book
                case 2: {

                    System.out.print("Enter Book ID to update: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Book Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter New Author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter New Price: ");
                    double price = scanner.nextDouble();

                    System.out.print("Enter New Year: ");
                    int year = scanner.nextInt();

                    Book book = new Book(
                            bookId, name, author, price, year
                    );

                    libraryService.updateBook(book);

                    break;
                }

                // Delete Book
                case 3: {

                    System.out.print("Enter Book ID to delete: ");
                    int bookId = scanner.nextInt();

                    libraryService.deleteBook(bookId);

                    break;
                }

                // Find Book
                case 4: {

                    System.out.print("Enter Book ID to search: ");
                    int bookId = scanner.nextInt();

                    Book book = libraryService.findByBookId(bookId);

                    if (book != null) {
                        System.out.println("Book Found!");
                        System.out.println(book);
                    } else {
                        System.out.println("Book not found!");
                    }

                    break;
                }

                // Display All Books
                case 5: {

                    List<Book> books =
                            libraryService.displayAllBooks();

                    if (books.isEmpty()) {
                        System.out.println("No books available!");
                    } else {

                        System.out.println("\n===== BOOK DETAILS =====");

                        for (Book book : books) {
                            System.out.println(book);
                        }
                    }

                    break;
                }

                // Exit
                case 6: {

                    flag = false;
                    System.out.println("Thank you for using Library Management System!");

                    break;
                }

                default: {
                    System.out.println("Invalid choice! Please select 1-6.");
                }
            }
        }

        scanner.close();
    }
}
