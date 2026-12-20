import java.util.ArrayList;
import java.util.Scanner;
class Employee {
    String name;
    int salary;
    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}
public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Employee> employees = new ArrayList<>();
        double sum = 0;
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int salary = sc.nextInt();
            employees.add(new Employee(name, salary));
            sum += salary;
        }
        double average = sum / n;
        for (Employee e : employees) {
            if (e.salary > average) {
                System.out.println(e.name);
            }
        }
    }
}
