import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.FileWriter;
import java.io.IOException;

public class WebScraper {
    public static void main(String[] args) {
        String baseUrl = "https://books.toscrape.com/catalogue/page-";
        String csvFile = "products.csv";

        try (FileWriter writer = new FileWriter(csvFile)) {
            // Write CSV header
            writer.append("Product Name,Price,Rating\n");

            // Loop through first 5 pages
            for (int i = 1; i <= 5; i++) {
                String url = baseUrl + i + ".html";
                Document doc = Jsoup.connect(url).get();

                Elements products = doc.select("article.product_pod");

                for (Element product : products) {
                    String name = product.select("h3 a").attr("title");
                    String price = product.select(".price_color").text();
                    String rating = product.select("p.star-rating").attr("class")
                            .replace("star-rating", "").trim();

                    // Write data to CSV
                    writer.append(String.format("\"%s\",%s,%s\n", name, price, rating));
                }

                System.out.println("✅ Page " + i + " scraped successfully.");
            }

            System.out.println("\n🎉 Data extraction completed! Check 'products.csv' file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
