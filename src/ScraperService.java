import org.jsoup.*;
import org.jsoup.nodes.*;
import org.jsoup.select.*;
import java.io.*;
import java.util.*;

public class ScraperService {

    public List<Article> scrape(String url) {
        List<Article> list = new ArrayList<>();

        try {
            Document doc = Jsoup.connect(url).get();

            // Example: News headlines (h2 tags)
            // Elements elements = doc.select("h2 a");
            Elements elements = doc.select("h1 a, h2 a, h3 a");
            for (Element el : elements) {
                String title = el.text();
                String link = el.absUrl("href");

                if (!title.isEmpty()) {
                    list.add(new Article(title, link));
                }
            }

        } catch (IOException e) {
            System.out.println("Error fetching data!");
        }

        return list;
    }

    public void saveToFile(List<Article> articles) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("output/data.txt"))) {
            for (Article a : articles) {
                bw.write(a.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }
}