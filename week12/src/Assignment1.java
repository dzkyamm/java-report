import java.util.Scanner;

public class Assignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numberOfStudents;
        int total = 0;
        double average;

        System.out.print("Enter the number of students : ");
        numberOfStudents = sc.nextInt();

        int [] studentScores = new int[numberOfStudents];

        for (int i = 0; i < studentScores.length; i++) {
            System.out.print("Enter the score of student #" + (i+1) + ": ");
            studentScores[i] = sc.nextInt();
            total += studentScores[i];
        }

        //perhitungan rata rata
        System.out.println("===========RESULT===========");
        average =(double) total / studentScores.length;
        System.out.println("Total score : " + total);
        System.out.println("Average : " + average);
        
        //perhitungan highest dan lowest score
        int highest = studentScores[0];
        int lowest = studentScores[0];
        for (int i = 1; i < studentScores.length; i++) {
            if (studentScores[i] > highest) highest = studentScores[i];
            if (studentScores[i] < lowest) lowest = studentScores[i];
        }
        System.out.println("Highest score : " + highest);
        System.out.println("Lowest score : " + lowest);

        //perhitungan status kelulusan (PASS/FAIL)
        System.out.println("======STUDENT STATUS========");
        for (int i = 0; i < studentScores.length; i++) {
            String status = (studentScores[i] > 70)
            ? "PASS" : "FAIL";
            System.out.println("Status of the student #" + (i+1) + " : " + status);
        }
        System.out.println("============================");
        
    }
}
