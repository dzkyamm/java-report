package week14;
import java.util.Scanner;

public class LaundrySummaryAttendance21 {

    static void inputData(Scanner sc, String[] services, String[] days, int[][] data) {
        for (int i = 0; i < services.length; i++) {
            for (int j = 0; j < days.length; j++) {
                System.out.print("Weight of " + services[i] + " on " + days[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayTable(String[] services, int[] prices, String[] days, int[][] data) {
        System.out.printf("%-14s%-11s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%6s", day);
        }
        System.out.println();

        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-14sRp%-9d", services[i], prices[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%6d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    static void displayTopService(String[] services, int[][] data) {
        int topIndex = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, topIndex)) {
                topIndex = i;
            }
        }
        System.out.println("Service with the highest total weight: " + services[topIndex]
                + " (" + totalPerService(data, topIndex) + " kg)");
    }

    static int busiestDay(int[][] data) {
        int busiest = 0;
        int highest = -1;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (dayTotal > highest) {
                highest = dayTotal;
                busiest = j;
            }
        }
        return busiest;
    }

    static void displayIncome(String[] services, int[] prices, int[][] data) {
        int totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            int income = totalPerService(data, i) * prices[i];
            totalIncome += income;
            System.out.println(services[i] + ": Rp" + income);
        }
        System.out.println("Total income: Rp" + totalIncome);
    }

    static void report(String[] services, int[] prices, String[] days, int[][] data) {
        System.out.println("\nLaundry Weight Table (kg):");
        displayTable(services, prices, days, data);

        System.out.println("\nTotal weight per service:");
        for (int i = 0; i < services.length; i++) {
            System.out.println(services[i] + ": " + totalPerService(data, i) + " kg");
        }

        System.out.println();
        displayTopService(services, data);

        int busy = busiestDay(data);
        System.out.println("Busiest day: " + days[busy]);

        System.out.println("\nIncome per service:");
        displayIncome(services, prices, data);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
        int[] prices = {6000, 8000, 5000, 12000};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        int[][] data = new int[services.length][days.length];

        inputData(sc, services, days, data);
        report(services, prices, days, data);

        sc.close();
    }
}
