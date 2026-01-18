import java.util.Scanner;

public class NextDateCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter day: ");
        int day = scanner.nextInt();
        System.out.print("Enter month: ");
        int month = scanner.nextInt();
        System.out.print("Enter year: ");
        int year = scanner.nextInt();

        if (!isValidDate(day, month, year)) {
            System.out.println("Invalid date.");
            return;
        }

        System.out.println("Today: " + day + "/" + month + "/" + year);

        int nextDay = day;
        int nextMonth = month;
        int nextYear = year;

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        int[] daysInMonth = {31, isLeap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (day < daysInMonth[month - 1]) {
            nextDay++;
        } else if (month < 12) {
            nextDay = 1;
            nextMonth++;
        } else {
            nextDay = 1;
            nextMonth = 1;
            nextYear++;
        }

        System.out.println("Next Date: " + nextDay + "/" + nextMonth + "/" + nextYear);
    }

    private static boolean isValidDate(int day, int month, int year) {
        if (month < 1 || month > 12 || day < 1) {
            return false;
        }
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        int[] daysInMonth = {31, isLeap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        return day <= daysInMonth[month - 1];
    }
}