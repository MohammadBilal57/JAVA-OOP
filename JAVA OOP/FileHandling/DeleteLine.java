package FileHandling;

import java.nio.file.*;
import java.util.*;

public class DeleteLine {
    public static void main(String[] args) {
        try {
            List<String> lines = Files.readAllLines(Paths.get("example.txt"));

            int deleteLine = 3; // line to delete (1-based index)
            if (deleteLine > 0 && deleteLine <= lines.size()) {
                lines.remove(deleteLine - 1);
            }

            Files.write(Paths.get("example.txt"), lines);

            System.out.println("Line deleted!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
