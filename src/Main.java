import java.util.*;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ScraperService service = new ScraperService();

            System.out.println("Enter Website URL:");
            String url = sc.nextLine();

            List<Article> articles = service.scrape(url);

            if (articles.isEmpty()) {
                System.out.println("No data found!");
                return;
            }

            System.out.println("\n--- Scraped Data ---");
            for (Article a : articles) {
                System.out.println(a);
            }

            System.out.println("Save to file? (yes/no)");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("yes")) {
                service.saveToFile(articles);
                System.out.println("Data saved in output/data.txt");
            }
        }
    }
}