# 📚 Web Scraping using JSoup

## 📌 Project Overview

The **Web Scraping using JSoup** project is a Java console application developed to extract book information from a website using the JSoup library. The application connects to a webpage, downloads the HTML content, extracts useful information such as book title, price, rating, and availability, and stores the extracted data in a CSV file.

This project demonstrates how Java can be used for web scraping, HTML parsing, file handling, and data processing in a clean and modular architecture.

---

# 🎯 Objectives

- Learn web scraping using Java.
- Parse HTML documents using JSoup.
- Extract structured information from websites.
- Store scraped data in CSV format.
- Practice Maven dependency management.
- Improve exception handling techniques.
- Follow a clean project architecture.

---

# ✨ Features

- Connect to a website using JSoup
- Download webpage HTML
- Parse HTML content
- Extract book details
- Store extracted data into CSV
- Display extracted information in the console
- Handle invalid URLs and connection failures
- Clean and modular code structure

---

# 🛠 Technologies Used

- Java 17 (or above)
- Maven
- JSoup
- File Handling
- Collections Framework
- Exception Handling
- OOP Concepts
- CSV File Processing

---

# 📂 Project Structure

```
WebScraperUsingJSoup
│
├── src
│   ├── main
│   │   ├── java
│   │   │
│   │   │── com
│   │   │    └── aarthi
│   │   │         └── webscraper
│   │   │
│   │   │             ├── Main.java
│   │   │             ├── model
│   │   │             │      └── Book.java
│   │   │             ├── service
│   │   │             │      └── WebScraperService.java
│   │   │             ├── util
│   │   │             │      ├── CSVWriter.java
│   │   │             │      └── Constants.java
│   │   │             └── exception
│   │   │                    └── ScraperException.java
│   │   │
│   │   └── resources
│   │
│   └── test
│
├── scraped_books.csv
├── pom.xml
└── README.md
```

---

# 📦 Package Description

## model

Contains model classes used to represent scraped data.

### Book.java

Stores:

- Book Name
- Price
- Rating
- Availability

---

## service

Contains the business logic.

### WebScraperService.java

Responsible for

- Connecting to website
- Downloading HTML
- Parsing HTML
- Extracting book details
- Returning extracted data

---

## util

Contains helper classes.

### CSVWriter.java

Responsible for

- Creating CSV
- Writing headers
- Saving book details

### Constants.java

Stores

- Website URL
- CSV filename
- CSS Selectors

---

## exception

Contains custom exception classes.

### ScraperException.java

Used for

- Invalid URL
- Website unavailable
- CSV writing errors

---

# 🔄 Application Workflow

```
Start Application
        │
        ▼
Connect to Website
        │
        ▼
Download HTML
        │
        ▼
Parse HTML Document
        │
        ▼
Extract Book Details
        │
        ▼
Store in ArrayList
        │
        ▼
Generate CSV File
        │
        ▼
Display Success Message
```

---

# 📁 Files Generated

```
scraped_books.csv
```

The CSV file stores the extracted information for future analysis.

---

# ⚙ Maven Dependency

```xml
<dependency>
    <groupId>org.jsoup</groupId>
    <artifactId>jsoup</artifactId>
    <version>1.18.1</version>
</dependency>
```

---

# ▶ How to Run

1. Clone the repository.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Update Maven dependencies.
4. Run Main.java.
5. The application connects to the website.
6. Extracted data is displayed in the console.
7. CSV file is generated automatically.

---

# ⚠ Exception Handling

The application handles:

- Invalid URL
- Website not reachable
- Connection timeout
- Missing HTML elements
- File writing errors
- IO Exceptions

---

# 📚 Java Concepts Used

- Classes and Objects
- Packages
- Methods
- OOP
- Collections
- ArrayList
- File Handling
- Exception Handling
- Maven
- External Libraries
- JSoup
- CSV Processing

---

# 💼 Skills Demonstrated

- Web Scraping
- HTML Parsing
- Data Extraction
- File Handling
- CSV Generation
- Maven Project Management
- Exception Handling
- Modular Programming
- Clean Code Practices

---