import java.util.ArrayList;
import java.util.Scanner;
class Circle {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    double area() {
        return Math.PI * this.radius * this.radius;
    }
    double circumference() {
        return 2 * Math.PI * this.radius;
    }
}
public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Circle> circles = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            double radius = sc.nextDouble();
            circles.add(new Circle(radius));
        }
        for (Circle c : circles) {
            System.out.printf("%.2f %.2f%n", c.area(), c.circumference());
        }
    }
}
