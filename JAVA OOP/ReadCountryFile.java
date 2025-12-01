import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class CountryInfo {
    String Code, Name, Continent, Region, SurfaceArea;
    long Population;

    CountryInfo(String line) {
        String[] parts = line.split("\t");
        this.Code = parts[0];
        this.Name = parts[1];
        this.Continent = parts[2];
        this.Region = parts[3];
        this.SurfaceArea = parts[4];
        this.Population = Long.parseLong(parts[5]);
    }

    void display() {
        System.out.println("Code: " + Code);
        System.out.println("Name: " + Name);
        System.out.println("Continent: " + Continent);
        System.out.println("Region: " + Region);
        System.out.println("SurfaceArea: " + SurfaceArea);
    }
}

public class ReadCountryFile {
    public static void main(String[] args) {
        try {
            File file = new File("countryInfo.txt");
            Scanner sc = new Scanner(file);

            sc.nextLine(); // skip header row

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                CountryInfo c = new CountryInfo(line);
                c.display();
            }

            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
    }
}
