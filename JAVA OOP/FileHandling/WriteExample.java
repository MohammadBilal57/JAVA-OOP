// package FileHandling;

// import java.io.FileWriter;
// import java.io.IOException;

// public class WriteExample {
//     public static void main(String[] args) {
//         try {
//             FileWriter writer = new FileWriter("example.txt");
//             writer.write("Hello, this is a sample text file.\n");
//             writer.write("Writing another line.");
//             writer.close(); // mandatory
//             System.out.println("File written successfully!");
//         } catch (IOException e) {
//             System.out.println("Error writing file: " + e.getMessage());
//         }
//     }
// }

package FileHandling;

import java.io.*;

public class WriteExample {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("Example.txt");
            writer.write("Hello, I am writing in this file \n");
            writer.write("My name is Bilal");
            writer.close();
            System.out.println("File Written Successfully");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}