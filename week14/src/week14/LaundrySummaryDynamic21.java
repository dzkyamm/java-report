package week14;
import java.util.Scanner;

public class LaundrySummaryDynamic21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of services: ");
        int numServices = sc.nextInt();
        System.out.print("Enter the number of days: ");
        int numDays = sc.nextInt();
        sc.nextLine();

        String[] services = new String[numServices];
        int[] prices = new int[numServices];
        for (int i = 0; i < numServices; i++) {
            System.out.print("Name of service " + (i + 1) + ": ");
            services[i] = sc.nextLine();
            System.out.print("Price per kg of " + services[i] + ": ");
            prices[i] = sc.nextInt();
            sc.nextLine();
        }

        String[] days = new String[numDays];
        for (int j = 0; j < numDays; j++) {
            days[j] = "Day " + (j + 1);
        }

        int[][] data = new int[numServices][numDays];
        LaundrySummaryAttendance21.inputData(sc, services, days, data);
        LaundrySummaryAttendance21.report(services, prices, days, data);

        sc.close();
    }
}
