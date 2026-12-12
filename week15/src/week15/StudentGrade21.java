package week15;
import java.util.Scanner;
public class StudentGrade21 {
    public static double calculateFinalGrade(double quiz, double midterm, double finalExam, double averageAssignment) {
        double finalGrade = (0.35 * quiz) + (0.15 * midterm) + (0.30 * finalExam) + (0.20 * averageAssignment);

        return finalGrade;
    }

    public static String determineStatus(double finalGrade) {
        if (finalGrade > 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int studentCount = 0;
        int passCount = 0;
        int failCount = 0;

        String choice;

        do {
            System.out.print("\nEnter student name: ");
            String name = sc.next();

            System.out.print("Enter Quiz score: ");
            double quiz = sc.nextDouble();

            while (quiz < 0 || quiz > 100) {
                System.out.print("Invalid score, please try again: ");
                quiz = sc.nextDouble();
            }

            System.out.print("Enter Midterm score: ");
            double midterm = sc.nextDouble();

            while (midterm < 0 || midterm > 100) {
                System.out.print("Invalid score, please try again: ");
                midterm = sc.nextDouble();
            }

            System.out.print("Enter Final Exam score: ");
            double finalExam = sc.nextDouble();

            while (finalExam < 0 || finalExam > 100) {
                System.out.print("Invalid score, please try again: ");
                finalExam = sc.nextDouble();
            }

            double totalAssignment = 0;

            for (int i = 0; i < 5; i++) {
                System.out.print("Enter Assignment " + (i + 1) + " score: ");
                double assignment = sc.nextDouble();

                while (assignment < 0 || assignment > 100) {
                    System.out.print("Invalid score, please try again: ");
                    assignment = sc.nextDouble();
                }

                totalAssignment += assignment;
            }

            double averageAssignment = totalAssignment / 5;

            double finalGrade = calculateFinalGrade(quiz, midterm, finalExam, averageAssignment);

            String status = determineStatus(finalGrade);

            System.out.println("\nStudent Name: " + name);
            System.out.println("Average Assignment: " + averageAssignment);
            System.out.println("Final Grade: " + finalGrade);
            System.out.println("Status: " + status);

            studentCount++;

            if (status.equals("PASS")) {
                passCount++;
            } else {
                failCount++;
            }

            System.out.print("\nAdd another student? (y/n): ");
            choice = sc.next();

        } while (choice.equalsIgnoreCase("y"));

        System.out.println("\nStudent Summary");
        System.out.println("Number of students: " + studentCount);
        System.out.println("Number of students passed: " + passCount);
        System.out.println("Number of students failed: " + failCount);

        sc.close();
    }
}