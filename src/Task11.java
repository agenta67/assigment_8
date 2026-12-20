import java.util.ArrayList;
import java.util.Collections;
class Date implements Comparable<Date> {
    int day;
    int month;
    int year;
    Date() {
        this.day = 1;
        this.month = 1;
        this.year = 2000;
    }
    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }
    boolean isLeapYear() {
        return (this.year % 4 == 0 && this.year % 100 != 0) || (this.year % 400 == 0);
    }
    int daysInMonth(int m, int y) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (m == 2) {
            boolean leap = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
            return leap ? 29 : 28;
        }
        return days[m - 1];
    }
    boolean isValidDate() {
        if (this.year < 1 || this.month < 1 || this.month > 12) {
            return false;
        }
        int maxDays = daysInMonth(this.month, this.year);
        return this.day >= 1 && this.day <= maxDays;
    }
    boolean updateDate(int d, int m, int y) {
        Date temp = new Date(d, m, y);
        if (!temp.isValidDate()) {
            return false;
        }
        this.day = d;
        this.month = m;
        this.year = y;
        return true;
    }
    int toTotalDays() {
        int y = this.year - 1;
        int total = y * 365 + y / 4 - y / 100 + y / 400;
        for (int m = 1; m < this.month; m++) {
            total += daysInMonth(m, this.year);
        }
        total += this.day;
        return total;
    }
    String getDayOfWeek() {
        if (!isValidDate()) {
            return "Invalid Date";
        }
        String[] names = {
                "Monday", "Tuesday", "Wednesday", "Thursday",
                "Friday", "Saturday", "Sunday"
        };
        int index = (toTotalDays() - 1) % 7;
        return names[index];
    }
    int calculateDifference(Date otherDate) {
        return Math.abs(this.toTotalDays() - otherDate.toTotalDays());
    }
    void printDate() {
        String[] months = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        };
        if (!isValidDate()) {
            System.out.println("Invalid date: " + this.day + "/" + this.month + "/" + this.year);
            return;
        }
        System.out.println(months[this.month - 1] + " " + this.day + ", " + this.year);
    }
    public int compareTo(Date other) {
        if (this.year != other.year) {
            return Integer.compare(this.year, other.year);
        }
        if (this.month != other.month) {
            return Integer.compare(this.month, other.month);
        }
        return Integer.compare(this.day, other.day);
    }
    public String toString() {
        return String.format("%04d-%02d-%02d", this.year, this.month, this.day);
    }
}

public class Task11 {
    public static void main(String[] args) {
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024); // valid leap year
        Date invalid1 = new Date(29, 2, 2023); // invalid (not leap year)
        Date invalid2 = new Date(31, 4, 2025); // invalid (April has 30 days)
        System.out.println("d1 valid: " + d1.isValidDate());
        System.out.println("d2 valid: " + d2.isValidDate());
        System.out.println("invalid1 valid: " + invalid1.isValidDate());
        System.out.println("invalid2 valid: " + invalid2.isValidDate());
        if (!d1.updateDate(15, 3, 2023)) {
            System.out.println("Error: failed to update d1.");
        }
        if (!d1.updateDate(30, 2, 2023)) {
            System.out.println("Error: 30/2/2023 is not a valid date; d1 kept its previous value.");
        }
        d1.printDate();
        System.out.println("Day of week for d1: " + d1.getDayOfWeek());
        System.out.println("Day of week for d2: " + d2.getDayOfWeek());
        Date start = new Date(1, 1, 2023);
        Date end = new Date(1, 1, 2025);
        System.out.println("Difference between " + start + " and " + end + ": "
                + start.calculateDifference(end) + " days");
        ArrayList<Date> dates = new ArrayList<>();
        dates.add(new Date(10, 5, 2025));
        dates.add(new Date(1, 1, 2023));
        dates.add(new Date(29, 2, 2024));
        dates.add(new Date(5, 5, 2025));
        dates.add(new Date(20, 12, 2023));
        Collections.sort(dates);
        System.out.println("Sorted dates:");
        for (Date d : dates) {
            d.printDate();
        }
    }
}
