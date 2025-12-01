import java.io.*;
import java.io.IOException;
// import java.util.Scanner;

public class FileHandling {
    public static void main(String[] args) {

        try {
            File file = new File("example.txt");
            if (file.createNewFile()) {
                System.out.println("Created A new File: " + file.getName());
            } else {
                System.out.println("File Already Exist");
            }

        } catch (IOException e) {
            System.out.println("An Error Occurred");
        }

        // try {
        // File filepath = new File("countryInfo.txt");
        // Scanner reader = new Scanner(filepath);
        // while (reader.hasNextLine()) {
        // String data = reader.nextLine();
        // System.out.println(data);
        // }
        // reader.close();
        // } catch (IOException e) {
        // System.out.println("An Error occurred");
        // }

        // try {
        // FileWriter writer = new FileWriter("countryInfo.txt");
        // writer.write("I have Writing in this file");
        // writer.close();
        // System.out.println("Successfully wrote in this file");
        // } catch (IOException e) {
        // System.out.println("An Error Occurred");
        // }

        try {
            File deleteFile = new File("example.txt");
            if (deleteFile.delete()) {
                System.out.println("File is Deleted: " + deleteFile.getName());
            } else {
                System.out.println("File is Not Deleted");
            }
        } catch (Exception e) {
            System.out.println("An Error Occurred");
        }

    }
}