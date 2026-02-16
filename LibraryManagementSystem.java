package com.lpu.testtt;

import java.util.HashMap;

public class LibraryManagementSystem {

    public static class Book {
        String isbn;
        String title;
        boolean isAvailable;

        public Book(String isbn, String title, boolean isAvailable) {
            this.isbn = isbn;
            this.title = title;
            this.isAvailable = isAvailable;
        }

        public String toString() {
            return "Book{" +
                    "isbn='" + isbn + '\'' +
                    ", title='" + title + '\'' +
                    ", isAvailable=" + isAvailable +
                    '}';
        }
    }

    public static class BookNotFoundException extends Exception {
        public BookNotFoundException(String message) {
            super(message);
        }
    }

    public static class Library {

        HashMap<String, Book> books = new HashMap<>();
        int totalBooksCount = 0;

        public void addBook(Book book) {
            books.put(book.isbn, book);
            if (book.isAvailable) {
                totalBooksCount++;
            }
        }

        public void borrowBook(String isbn) throws BookNotFoundException {

            if (!books.containsKey(isbn)) {
                throw new BookNotFoundException("Book not found");
            }

            Book book = books.get(isbn);

            if (!book.isAvailable) {
                throw new IllegalStateException("Book already borrowed");
            }

            book.isAvailable = false;
            totalBooksCount--;
        }

        public void displayTotalAvailableBooks() {
            System.out.println("Total Available Books: " + totalBooksCount);
        }
    }

    public static void main(String[] args) {

        Library library = new Library();

        Book book1 = new Book("ISBN123", "Java Basics", true);
        Book book2 = new Book("ISBN456", "Data Structures", false);

        library.addBook(book1);
        library.addBook(book2);

        library.displayTotalAvailableBooks();

        try {
            library.borrowBook("ISBN123");
            System.out.println("Borrowed ISBN123 successfully.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        library.displayTotalAvailableBooks();
    }
}
