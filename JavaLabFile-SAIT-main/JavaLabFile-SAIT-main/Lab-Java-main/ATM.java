import java.util.Scanner;

class ATM {
    int pin = 1234;
    double balance = 10000;

    void checkPin(int p) {
        if (p == pin) {
            System.out.println("PIN Verified");
            System.out.println("Current Balance = " + balance);
        } else {
            System.out.println("Invalid PIN");
        }
    }
}

public class ATMDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM();

        System.out.print("Enter PIN: ");
        int p = sc.nextInt();

        atm.checkPin(p);

        sc.close();
    }
}