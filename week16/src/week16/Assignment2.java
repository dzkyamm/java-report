package week16;
import java.util.Scanner;
public class Assignment2 {
    static double calculateDiscount(double price, int stages, int currentStage) {
        if (stages == 0) {
            return price;
        }

        double newPrice = price * 0.90;

        System.out.printf("Price after discount stage %d: Rp%.2f%n",
                currentStage, newPrice);

        return calculateDiscount(newPrice, stages - 1, currentStage + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the initial price: ");
        double initialPrice = sc.nextDouble();

        System.out.print("Enter the number of discount stages: ");
        int stages = sc.nextInt();

        double finalPrice = calculateDiscount(initialPrice, stages, 1);

        System.out.printf("%nFinal price: Rp%.2f%n", finalPrice);

        sc.close();
    }
}