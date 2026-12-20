import java.util.ArrayList;
import java.util.Scanner;
class LibraryBook {
    String title;
    String author;
    int year;
    LibraryBook(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
    public String toString() {
        return this.title + " " + this.author + " " + this.year;
    }
}
public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<LibraryBook> books = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            int lastSpace = line.lastIndexOf(' ');
            int year = Integer.parseInt(line.substring(lastSpace + 1));
            String beforeYear = line.substring(0, lastSpace).trim();
            int secondLastSpace = beforeYear.lastIndexOf(' ');
            String author = beforeYear.substring(secondLastSpace + 1);
            String title = beforeYear.substring(0, secondLastSpace).trim();
            books.add(new LibraryBook(title, author, year));
        }
        for (LibraryBook b : books) {
            if (b.year > 2000) {
                System.out.println(b);
            }
        }
    }
}
