package FileHandling;

import java.nio.file.Files;
import java.nio.file.Paths;

public class ReplaceExample {
    public static void main(String[] args) {
        try {
            String content = new String(Files.readAllBytes(Paths.get("example.txt")));

            content = content.replace("Hello", "Hi"); // replace text

            Files.write(Paths.get("example.txt"), content.getBytes());

            System.out.println("Text replaced!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}