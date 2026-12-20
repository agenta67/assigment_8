import java.util.ArrayList;
import java.util.Scanner;
class ExamStudent {
    String name;
    int mathScore;
    int physicsScore;
    int chemistryScore;
    ExamStudent(String name, int mathScore, int physicsScore, int chemistryScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
    }
    double average() {
        return (this.mathScore + this.physicsScore + this.chemistryScore) / 3.0;
    }
    boolean hasPassed() {
        return this.mathScore >= 50 && this.physicsScore >= 50 && this.chemistryScore >= 50;
    }
}
public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<ExamStudent> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int math = sc.nextInt();
            int physics = sc.nextInt();
            int chemistry = sc.nextInt();
            students.add(new ExamStudent(name, math, physics, chemistry));
        }
        for (ExamStudent s : students) {
            if (s.hasPassed()) {
                System.out.println(s.name + " " + s.average());
            }
        }
    }
}
