import java.util.Scanner;
class Fraction {
    int numerator;
    int denominator;
    Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
        reduce();
    }
    int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }
    void reduce() {
        int divisor = gcd(this.numerator, this.denominator);
        this.numerator /= divisor;
        this.denominator /= divisor;
        if (this.denominator < 0) {
            this.numerator = -this.numerator;
            this.denominator = -this.denominator;
        }
    }
    Fraction add(Fraction other) {
        int num = this.numerator * other.denominator + other.numerator * this.denominator;
        int den = this.denominator * other.denominator;
        return new Fraction(num, den);
    }
    public String toString() {
        return this.numerator + "/" + this.denominator;
    }
}
public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int d1 = sc.nextInt();
        Fraction f1 = new Fraction(n1, d1);
        int n2 = sc.nextInt();
        int d2 = sc.nextInt();
        Fraction f2 = new Fraction(n2, d2);
        Fraction sum = f1.add(f2);
        System.out.println(sum);
    }
}
