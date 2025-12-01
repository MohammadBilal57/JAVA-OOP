package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class AppendExample {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("example.txt", true); // true = append
            writer.write("\nThis line is appended to the file.");
            writer.close();
            System.out.println("Text appended!");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
