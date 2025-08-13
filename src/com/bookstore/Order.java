package com.bookstore;

import java.util.Date;

public class Order {
    private Book book;
    private Date orderDate;

    // Constructor
    public Order(Book book) {
        this.book = book;
        this.orderDate = new Date();
    }

    public void printOrderDetails() {
        System.out.println("Order Details:");
        System.out.println("Book: " + book.getTitle());
        System.out.println("Order Date: " + orderDate);
    }
}
