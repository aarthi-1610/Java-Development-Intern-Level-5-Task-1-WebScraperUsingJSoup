package com.aarthi.webscraper.util;

import com.aarthi.webscraper.model.Book;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVWriter {

    public static void writeBooksToCsv(List<Book> books) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(Constants.CSV_FILE_NAME))) {
            writer.write("Name,Price,Rating,Availability");
            writer.newLine();

            for (Book book : books) {
                writer.write(book.toCsv());
                writer.newLine();
            }
        }
    }
}