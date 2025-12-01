package WebCrawler;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SimpleCrawler {

    public static void main(String[] args) {
        String url = "https://wikipedia.org";
        crawl(url);
    }

    public static void crawl(String url) {
        try {
            // Open connection to URL
            URL website = new URL("https://wikipedia.org");
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(website.openStream()));

            StringBuilder html = new StringBuilder();
            String line;

            // Read whole HTML page
            while ((line = br.readLine()) != null) {
                html.append(line);
            }
            br.close();

            // Print downloaded HTML
            System.out.println("=== HTML CONTENT ===");
            System.out.println(html.toString());

            // Extract all links using regex
            System.out.println("\n=== LINKS FOUND ===");
            Pattern p = Pattern.compile("href=\"(.*?)\"");
            Matcher m = p.matcher(html.toString());

            while (m.find()) {
                System.out.println(m.group(1));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
