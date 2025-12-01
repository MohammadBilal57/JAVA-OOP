import java.io.*;
import java.time.*;
import java.time.format.*;
import java.util.*;

public class SalesDataProcessor {

    public static void main(String[] args) {
        String filename = "sales.txt";
        List<SalesRecord> records = new ArrayList<>();

        try {
            records = parseSalesData(filename);

            // Display records with day of week
            System.out.println("Sales Records with Day of Week:");
            System.out.println("=".repeat(100));
            System.out.printf("%-15s %-12s %-10s %-10s %-12s %6s %10s %12s%n",
                    "Date", "Day of Week", "Region", "Rep ID", "Product", "Qty", "Price", "Total");
            System.out.println("=".repeat(100));

            double grandTotal = 0;
            for (SalesRecord record : records) {
                double salesAmount = record.quantity * record.unitPrice;
                grandTotal += salesAmount;

                System.out.printf("%-15s %-12s %-10s %-10s %-12s %6d %10.2f %12.2f%n",
                        record.dateStr,
                        record.dayOfWeek,
                        record.region,
                        record.repId,
                        record.product,
                        record.quantity,
                        record.unitPrice,
                        salesAmount);
            }

            System.out.println("=".repeat(100));
            System.out.printf("Total Sales Amount: $%.2f%n", grandTotal);
            System.out.println("=".repeat(100));

            // Additional analysis by day of week
            analyzeSalesByDayOfWeek(records);

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error processing data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static List<SalesRecord> parseSalesData(String filename) throws IOException {
        List<SalesRecord> records = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filename));

        String line = br.readLine(); // Skip header

        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\t");
            if (parts.length >= 6) {
                try {
                    String dateStr = parts[0].trim();
                    LocalDate date = parseDate(dateStr);
                    String dayOfWeek = date.getDayOfWeek().toString();

                    SalesRecord record = new SalesRecord(
                            dateStr,
                            date,
                            dayOfWeek,
                            parts[1].trim(),
                            parts[2].trim(),
                            parts[3].trim(),
                            Integer.parseInt(parts[4].trim()),
                            Double.parseDouble(parts[5].trim()));
                    records.add(record);
                } catch (Exception e) {
                    System.err.println("Error parsing line: " + line);
                    e.printStackTrace();
                }
            }
        }
        br.close();
        return records;
    }

    private static LocalDate parseDate(String dateStr) {
        // Define possible date formats
        DateTimeFormatter[] formatters = {
                DateTimeFormatter.ofPattern("d-MMM-yyyy", Locale.ENGLISH),
                DateTimeFormatter.ofPattern("MMM-dd-yy", Locale.ENGLISH),
                DateTimeFormatter.ofPattern("d-MMM-yy", Locale.ENGLISH)
        };

        for (DateTimeFormatter formatter : formatters) {
            try {
                return LocalDate.parse(dateStr, formatter);
            } catch (DateTimeParseException e) {
                // Try next formatter
            }
        }

        throw new IllegalArgumentException("Unable to parse date: " + dateStr);
    }

    private static void analyzeSalesByDayOfWeek(List<SalesRecord> records) {
        Map<String, Double> salesByDay = new LinkedHashMap<>();
        Map<String, Integer> countByDay = new LinkedHashMap<>();

        // Initialize with days of week in order
        String[] days = { "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY" };
        for (String day : days) {
            salesByDay.put(day, 0.0);
            countByDay.put(day, 0);
        }

        // Calculate totals by day
        for (SalesRecord record : records) {
            double salesAmount = record.quantity * record.unitPrice;
            String day = record.dayOfWeek;
            salesByDay.put(day, salesByDay.get(day) + salesAmount);
            countByDay.put(day, countByDay.get(day) + 1);
        }

        // Display analysis
        System.out.println("\nSales Analysis by Day of Week:");
        System.out.println("=".repeat(70));
        System.out.printf("%-12s %15s %15s %15s%n", "Day", "Total Sales", "Transactions", "Avg per Trans");
        System.out.println("=".repeat(70));

        for (String day : days) {
            double total = salesByDay.get(day);
            int count = countByDay.get(day);
            double avg = count > 0 ? total / count : 0;

            System.out.printf("%-12s $%14.2f %15d $%14.2f%n", day, total, count, avg);
        }
        System.out.println("=".repeat(70));
    }

    static class SalesRecord {
        String dateStr;
        LocalDate date;
        String dayOfWeek;
        String region;
        String repId;
        String product;
        int quantity;
        double unitPrice;

        SalesRecord(String dateStr, LocalDate date, String dayOfWeek, String region,
                String repId, String product, int quantity, double unitPrice) {
            this.dateStr = dateStr;
            this.date = date;
            this.dayOfWeek = dayOfWeek;
            this.region = region;
            this.repId = repId;
            this.product = product;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
        }
    }
}