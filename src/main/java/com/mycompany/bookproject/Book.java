package com.mycompany.bookproject;

public class Book {

    // Fields (variables for each book)
    private String title;
    private double price;

    // Parameterised constructor
    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    // Getter for title
    public String getTitle() {
        return title;
    }

    // Setter for price (only allow positive values)
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Price must be positive.");
        }
    }

    // Main method to test the class
    public static void main(String[] args) {
        // Create a Book object
        Book myBook = new Book("Java Basics", 150.0);

        // Print the title
        System.out.println("Book Title: " + myBook.getTitle());
    }
}