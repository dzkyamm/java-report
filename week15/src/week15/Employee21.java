package week15;
import java.util.Scanner;
public class Employee21 {
    public static int findMaxHours(int[] hours) {
        int max = hours[0];

        for (int i = 1; i < hours.length; i++) {
            if (hours[i] > max) {
                max = hours[i];
            }
        }

        return max;
    }

    public static String determineOvertimeStatus(int totalHours) {
        if (totalHours > 40) {
            return "OVERTIME";
        } else {
            return "NO OVERTIME";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int employeeCount = sc.nextInt();

        String[] names = new String[employeeCount];
        int[][] workingHours = new int[employeeCount][5];

        for (int i = 0; i < employeeCount; i++) {
            System.out.print("Enter employee name: ");
            names[i] = sc.next();

            for (int j = 0; j < 5; j++) {
                System.out.print("Enter working hours for day " + (j + 1) + ": ");
                int hours = sc.nextInt();

                while (hours < 0 || hours > 12) {
                    System.out.println("Invalid hours, please try again!");
                    System.out.print("Enter working hours for day " + (j + 1) + ": ");
                    hours = sc.nextInt();
                }

                workingHours[i][j] = hours;
            }
        }

        for (int i = 0; i < employeeCount; i++) {
            int total = 0;

            for (int j = 0; j < 5; j++) {
                total += workingHours[i][j];
            }

            int maxHours = findMaxHours(workingHours[i]);
            String status = determineOvertimeStatus(total);

            System.out.println("\nEmployee: " + names[i]);
            System.out.println("Total working hours: " + total);
            System.out.println("Maximum hours in a day: " + maxHours);
            System.out.println("Status: " + status);
        }

        int[] dailyTotals = new int[5];

        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < employeeCount; i++) {
                dailyTotals[j] += workingHours[i][j];
            }
        }

        System.out.println("\nTotal working hours for each day:");

        int maxDay = 0;

        for (int j = 0; j < 5; j++) {
            System.out.println("Day " + (j + 1) + ": " + dailyTotals[j]);

            if (dailyTotals[j] > dailyTotals[maxDay]) {
                maxDay = j;
            }
        }

        System.out.println("Day with the highest total working hours: Day " + (maxDay + 1));

        sc.close();
    }
}