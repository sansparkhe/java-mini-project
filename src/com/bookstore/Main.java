package com.bookstore;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n--- Bookstore Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Update Book");
            System.out.println("4. View All Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    // Add book
                    System.out.print("Enter Book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter book author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter book price: ");
                    double price = scanner.nextDouble();
                    System.out.print("Enter book stock: ");
                    int stock = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    Book newBook = new Book(bookId, title, author, price, stock);
                    inventory.addBook(newBook);
                    break;

                case 2:
                    // Delete book
                    System.out.print("Enter the ID of the book to delete: ");
                    int bookToDelete = scanner.nextInt();
                    inventory.deleteBook(bookToDelete);
                    break;

                case 3:
                    // Update book
                    System.out.print("Enter the ID of the book to update: ");
                    int bookToUpdateId = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    inventory.updateBook(bookToUpdateId, scanner);
                    break;

                case 4:
                    // View all books
                    inventory.displayInventory();
                    break;

                case 5:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 5);

        scanner.close();
    }
}
