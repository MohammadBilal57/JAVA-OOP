// package FileHandling;

// import java.io.BufferedReader;
// import java.io.FileReader;
// import java.io.IOException;

// public class ReadExample {
//     public static void main(String[] args) {
//         try {
//             BufferedReader reader = new BufferedReader(new FileReader("example.txt"));
//             String line;

//             while ((line = reader.readLine()) != null) {
//                 System.out.println(line); // print each line
//             }

//             reader.close();
//         } catch (IOException e) {
//             System.out.println("Error reading file: " + e.getMessage());
//         }
//     }
// }

package FileHandling;

import java.io.*;

public class ReadExample {
    public static void main(String[] args) {
        try {
            BufferedReader filereader = new BufferedReader(new FileReader("Example.txt"));
            String line;

            while ((line = filereader.readLine()) != null) {
                System.out.println(line);
            }
            filereader.close();
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}