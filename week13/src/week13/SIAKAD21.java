package week13;
import java.util.Scanner;
public class SIAKAD21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] scores = new int [4][3];

        for (int i = 0; i < scores.length; i++) {
            System.out.println("Enter scores for student no. " + (i+1));
            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for coure " + (j+1) + ": ");
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }

            System.out.println("Average score : " + totalPerStudent / scores[i].length);
        }
        sc.close();
    }
}