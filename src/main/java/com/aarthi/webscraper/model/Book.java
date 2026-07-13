package com.aarthi.webscraper.model;

public class Book {
    private String name;
    private String price;
    private String rating;
    private String availability;

    public Book(String name, String price, String rating, String availability) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.availability = availability;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public String getRating() {
        return rating;
    }

    public String getAvailability() {
        return availability;
    }

    public String toCsv() {
        return escape(name) + "," + escape(price) + "," + escape(rating) + "," + escape(availability);
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\"", "\"\"");
    }

    @Override
    public String toString() {
        return "Book Name: " + name +
                ", Price: " + price +
                ", Rating: " + rating +
                ", Availability: " + availability;
    }
}