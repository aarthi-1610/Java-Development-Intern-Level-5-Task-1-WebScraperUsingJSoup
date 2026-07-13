package com.aarthi.webscraper.service;

import com.aarthi.webscraper.exception.ScraperException;
import com.aarthi.webscraper.model.Book;
import com.aarthi.webscraper.util.CSVWriter;
import com.aarthi.webscraper.util.Constants;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WebScraperService {

    public Document loadHtmlFile(String filePath) throws ScraperException {
        try {
            File file = new File(filePath);
            if (!file.exists() || !file.isFile()) {
                throw new ScraperException("HTML file not found.");
            }
            return Jsoup.parse(file, "UTF-8", "");
        } catch (IOException e) {
            throw new ScraperException("Unable to read HTML file.", e);
        }
    }

    public List<Book> extractBooks(Document doc) throws ScraperException {
        if (doc == null) {
            throw new ScraperException("Invalid HTML document.");
        }

        List<Book> books = new ArrayList<>();
        Elements bookElements = doc.select(Constants.BOOK_CONTAINER_SELECTOR);

        for (Element bookElement : bookElements) {
            Element titleElement = bookElement.selectFirst(Constants.TITLE_SELECTOR);
            Element priceElement = bookElement.selectFirst(Constants.PRICE_SELECTOR);
            Element ratingElement = bookElement.selectFirst(Constants.RATING_SELECTOR);
            Element availabilityElement = bookElement.selectFirst(Constants.AVAILABILITY_SELECTOR);

            String name = titleElement != null ? titleElement.attr("title").trim() : "N/A";
            String price = priceElement != null ? priceElement.text().trim() : "N/A";
            String ratingClass = ratingElement != null ? ratingElement.className().trim() : "";
            String rating = ratingClass.replace("star-rating", "").trim();
            if (rating.isEmpty()) {
                rating = "N/A";
            }
            String availability = availabilityElement != null ? availabilityElement.text().trim() : "N/A";

            books.add(new Book(name, price, rating, availability));
        }

        return books;
    }

    public void saveBooks(List<Book> books) throws ScraperException {
        try {
            CSVWriter.writeBooksToCsv(books);
        } catch (IOException e) {
            throw new ScraperException("CSV Write Error", e);
        }
    }

    public void displayBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {
            System.out.println(book);
        }
    }
}