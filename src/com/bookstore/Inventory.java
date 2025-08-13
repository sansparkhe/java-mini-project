package com.bookstore;

import java.util.ArrayList;
import java.util.Scanner;

public class Inventory {
    private ArrayList<Book> books;

    public Inventory() {
        books = new ArrayList<>();
    }

    // Add a book to the inventory
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }

    // Delete a book by BookId
    public void deleteBook(int BookId) {
        Book toRemove = null;
        for (Book book : books) {
            if (book.getBookId() == BookId) {
                toRemove = book;
                break;
            }
        }
        if (toRemove != null) {
            books.remove(toRemove);
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

    // Update the details of a book by BookId
    public void updateBook(int BookId, Scanner scanner) {
        for (Book book : books) {
            if (book.getBookId() == BookId) {
                System.out.print("Enter new title: ");
                String newTitle = scanner.next(); // Use nextLine() if you want to allow spaces in the title
                System.out.print("Enter new price: ");
                double newPrice = scanner.nextDouble();
                System.out.print("Enter new stock: ");
                int newStock = scanner.nextInt();
                
                // Update the book details
                book.setTitle(newTitle);
                book.setPrice(newPrice);
                book.setStock(newStock);
                System.out.println("Book updated successfully.");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    // Display the inventory
    public void displayInventory() {
        if (books.isEmpty()) {
            System.out.println("No books in inventory.");
        } else {
            for (Book book : books) {
                System.out.println(book.getBookId() + ". " + book.getTitle() + " by " + book.getAuthor() + " - Rs" + book.getPrice() + " [Stock: " + book.getStock() + "]");
            }
        }
    }
}