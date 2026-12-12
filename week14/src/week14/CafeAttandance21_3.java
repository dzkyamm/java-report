package week14;
import java.util.Scanner;
public class CafeAttandance21_3 {
    
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome," + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");

    }
    public static int calculateTotalPriceAttendance21(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        System.out.print("\nEnter the menu number you want to order: ");
        int menuChoice = sc.nextInt();
        System.out.print("Enter the number of items you want to order: ");
        int itemCount = sc.nextInt();

        int totalPayment = calculateTotalPriceAttendance21(menuChoice, itemCount);

        System.out.println("Total price for your order: Rp" + totalPayment);

        sc.close();
    }
}
