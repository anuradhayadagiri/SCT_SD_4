# 🛒 Java Web Scraper Project

A simple Java project that scrapes product information (name, price, and rating) from [BooksToScrape.com](https://books.toscrape.com/) using **JSoup** and stores the data in a CSV file.

## 🚀 Features
- Extracts product name, price, and rating
- Loops through multiple pages automatically
- Saves all data into `products.csv`

## 🧩 Technologies Used
- Java
- JSoup library
- CSV for structured data

## ⚙️ How to Run
1. Download JSoup from [https://jsoup.org/download](https://jsoup.org/download)
2. Place the `.jar` file in the `lib` folder
3. Compile:
   ```bash
   javac -cp lib/jsoup-1.21.2.jar src/WebScraper.java
