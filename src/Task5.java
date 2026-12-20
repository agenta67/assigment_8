import java.util.Scanner;
class BankAccount {
    String accountNumber;
    int balance;
    BankAccount(String accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void deposit(int amount) {
        this.balance += amount;
    }
    void withdraw(int amount) {
        this.balance -= amount;
    }
}
public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int initialBalance = sc.nextInt();
        BankAccount account = new BankAccount("ACC-1", initialBalance);
        while (sc.hasNext()) {
            String action = sc.next();
            if (action.equals("end")) {
                break;
            }
            int amount = sc.nextInt();
            if (action.equals("deposit")) {
                account.deposit(amount);
            } else if (action.equals("withdraw")) {
                account.withdraw(amount);
            }
        }
        System.out.println(account.balance);
    }
}
