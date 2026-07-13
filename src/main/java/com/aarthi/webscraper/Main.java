package com.aarthi.webscraper;

import com.aarthi.webscraper.exception.ScraperException;
import com.aarthi.webscraper.model.Book;
import com.aarthi.webscraper.service.WebScraperService;
import org.jsoup.nodes.Document;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WebScraperService service = new WebScraperService();

        System.out.println("===== Web Scraping using JSoup =====");
        System.out.print("Enter local HTML file path: ");
        String filePath = scanner.nextLine().trim();

        if (filePath.isEmpty()) {
            System.out.println("File path cannot be empty.");
            scanner.close();
            return;
        }

        try {
            Document doc = service.loadHtmlFile(filePath);
            List<Book> books = service.extractBooks(doc);

            System.out.println("\nScraped Books:");
            service.displayBooks(books);

            service.saveBooks(books);
            System.out.println("\nData saved to scraped_books.csv");

        } catch (ScraperException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}