package week16;
import java.util.Scanner;
public class Experiment3 {
    static double calculateProfit(double balance, int years) {
        if (years == 0) {
            return (balance);
        } else {
            return (1.11 * calculateProfit(balance, years - 1));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int initialBalance, years;

        System.out.print("Initial balance amount: ");
        initialBalance = sc.nextInt();
        System.out.print("Investment furation (years): ");
        years = sc.nextInt();

        System.out.print("Balance after " + years + " years: ");
        System.out.print(calculateProfit(initialBalance, years));
    }
}
