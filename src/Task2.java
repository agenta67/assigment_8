import java.util.Scanner;
class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    double distance(Point p) {
        int dx = p.x - this.x;
        int dy = p.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        Point p1 = new Point(x1, y1);
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        Point p2 = new Point(x2, y2);
        double dist = p1.distance(p2);
        System.out.printf("%.2f%n", dist);
    }
}
