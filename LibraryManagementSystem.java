package com.test3;
import java.util.HashMap;

public class LibraryManagementSystem {

        public static void main(String[] args) {
            Library library = new Library();

            library.addBook(new Book("ISBN123", "Java Basics",true));
            library.addBook(new Book("ISBN456", "Data Structures",false));


            try {
                System.out.println("Book borrowed successfully.");
                library.addBook(new Book("ISBN1234","Hello",true));


                //library.borrowBook("ISBN456");


            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
            System.out.println(library);
        }
    }


    // Custom Checked Exception
    class BookNotFoundException extends Exception {
        public BookNotFoundException(String message) {
            super(message);
        }
    }

    // Book Class
    class Book {
        String isbn;
        String title;
        boolean isAvailable;

        public Book(String isbn, String title,boolean isAvailable) {
            this.isbn = isbn;
            this.title = title;
            this.isAvailable = isAvailable;
        }
    }

    // Library Class
    class Library {

        private HashMap<String, Book> books = new HashMap<>();
        private int totalBooksCount = 0;

        // Method to add books
        public void addBook(Book book) {
            books.put(book.isbn, book);
            totalBooksCount++;
        }

        // Core borrowBook method

    }


