import java.util.Scanner;
public class Assignment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] menu = {"Fried Rice", "Fried Noodles", "Toast", "French Fries", "Pulled Tea", "Cappuccino", "Chocolate Ice"};
        int[] prices = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        String search;
        
        System.out.println("==========PRICELIST=========");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i+1) + ". " + (menu[i]) + " - " + prices[i]);
        }
        System.out.println("============================");
        
    //input
        System.out.print("How many orders? : ");
        int numberOfOrders;
        numberOfOrders = sc.nextInt();
        sc.nextLine();

    //order logic
        String[] orderedFoods = new String[numberOfOrders];
        int totalCost = 0;

        for (int j = 0; j < numberOfOrders; j++) {
            boolean found = false;
            System.out.print("Enter food name : ");
            search = sc.nextLine();

        for (int i = 0; i < menu.length; i++) {
            if (search.equalsIgnoreCase(menu[i])) {
                orderedFoods[j] = menu[i];
                totalCost += prices[i];
                found = true;
                System.out.println((j+1) + ". Selected food : " + menu[i]);
                System.out.println("   Price : Rp" + prices[i]);
                break;
            } 
        }
        
        if (!found) {
                System.out.println("Food not available.");
                j--;
            }
        }
        //totalC
        System.out.println("=========Payment Receipt=========");
        for (int i = 0; i < orderedFoods.length; i++) {
            System.out.println((i+1) + ". " + orderedFoods[i]);
        } 
        System.out.println("Total cost : " + totalCost);
        System.out.println("");
        System.out.println("=================================");

    }
}