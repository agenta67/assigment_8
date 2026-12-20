import java.util.ArrayList;
import java.util.Scanner;
class Temperature {
    String city;
    int value;
    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }
    public String toString() {
        return this.city + " " + this.value;
    }
}
public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Temperature> records = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String city = sc.next();
            int value = sc.nextInt();
            records.add(new Temperature(city, value));
        }
        int maxTemp = records.get(0).value;
        for (Temperature t : records) {
            if (t.value > maxTemp) {
                maxTemp = t.value;
            }
        }
        for (Temperature t : records) {
            if (t.value == maxTemp) {
                System.out.println(t);
            }
        }
    }
}
