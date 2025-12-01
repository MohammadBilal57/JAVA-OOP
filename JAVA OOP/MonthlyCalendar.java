import java.util.Scanner;

public class MonthlyCalendar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input year and month
        System.out.print("Enter year (e.g., 2026): ");
        int year = input.nextInt();

        System.out.print("Enter month (1-12): ");
        int month = input.nextInt();

        // Array of number of days in each month
        int[] daysInMonth = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

        // Check for leap year (February has 29 days)
        if (month == 2 && isLeapYear(year)) {
            daysInMonth[1] = 29;
        }

        // Print the calendar header
        System.out.println("\nCalendar for " + year + " - " + month);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // Get the day of the week for the 1st day of this month
        int firstDay = getDayOfWeek(year, month, 1);

        // Print spaces before the first day
        for (int i = 0; i < firstDay; i++) {
            System.out.print("    ");
        }

        // Print all days of the month
        for (int day = 1; day <= daysInMonth[month - 1]; day++) {
            System.out.printf("%3d ", day);

            // Move to the next line after Saturday
            if ((day + firstDay) % 7 == 0) {
                System.out.println();
            }
        }
    }

    // Function to check if a year is leap year
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // Zeller's Congruence Formula to calculate the day of week
    // 0 = Sunday, 1 = Monday, ..., 6 = Saturday
    public static int getDayOfWeek(int year, int month, int day) {
        if (month < 3) {
            month += 12;
            year -= 1;
        }
        int k = year % 100;
        int j = year / 100;
        int h = (day + 13 * (month + 1) / 5 + k + k / 4 + j / 4 + 5 * j) % 7;

        // Converting Zeller's output to match Sunday = 0
        int dayOfWeek = ((h + 6) % 7);
        return dayOfWeek;
    }
}
