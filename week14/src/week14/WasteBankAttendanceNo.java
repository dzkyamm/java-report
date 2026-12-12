package week14;
import java.util.Scanner;
public class WasteBankAttendanceNo {

    static Scanner sc = new Scanner(System.in);

    static double[] inputDeposits(int n) {
        double[] deposits = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter deposit weight for customer " + (i + 1) + ": ");
            deposits[i] = sc.nextDouble();
        }

        return deposits;
    }

    static void displayDeposits(double[] deposits) {
        System.out.println("\nDeposit List:");

        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Customer " + (i + 1) + ": " + deposits[i] + " kg");
        }
    }

    static double totalDeposits(double[] deposits) {
        double total = 0;

        for (int i = 0; i < deposits.length; i++) {
            total += deposits[i];
        }

        return total;
    }

    static double calculateBalance(double deposit, double pricePerKg) {
        return deposit * pricePerKg;
    }

    static int topDepositor(double[] deposits) {
        int maxIndex = 0;

        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[maxIndex]) {
                maxIndex = i;
            }
        }

        return maxIndex;
    }

    public static void main(String[] args) {
        System.out.print("Enter the number of customers: ");
        int n = sc.nextInt();

        double[] deposits = inputDeposits(n);

        displayDeposits(deposits);

        double total = totalDeposits(deposits);
        System.out.println("\nTotal Deposits: " + total + " kg");

        System.out.println("\nCustomer Balance:");

        for (int i = 0; i < deposits.length; i++) {
            double balance = calculateBalance(deposits[i], 3000);
            System.out.println("Customer " + (i + 1) + ": Rp" + balance);
        }

        int topIndex = topDepositor(deposits);

        System.out.println("\nTop Depositor: Customer " + (topIndex + 1));
        System.out.println("Highest Deposit: " + deposits[topIndex] + " kg");

        sc.close();
    }
}
