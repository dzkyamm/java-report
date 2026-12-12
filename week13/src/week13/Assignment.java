package week13;
import java.util.Scanner;

public class Assignment {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int numRespondent = 10;
        final int numQuestion = 6;

        int[][] survey = new int[numRespondent][numQuestion];

        int totalOverall = 0;

        for (int i = 0; i < survey.length; i++) {
            System.out.println("\nRespondent " + (i + 1));

            for (int j = 0; j < survey[i].length; j++) {
                System.out.print("Question " + (j + 1) + " (1-5): ");
                survey[i][j] = sc.nextInt();

                while (survey[i][j] < 1 || survey[i][j] > 5) {
                    System.out.println("Please enter a score between 1 and 5.");
                    System.out.print("Question " + (j + 1) + " (1-5): ");
                    survey[i][j] = sc.nextInt();
                }

                totalOverall += survey[i][j];
            }
        }

        System.out.println("\nAverage Score of Each Respondent:");

        for (int i = 0; i < survey.length; i++) {
            double totalPerRespondent = 0;

            for (int j = 0; j < survey[i].length; j++) {
                totalPerRespondent += survey[i][j];
            }

            System.out.printf("Respondent %d: %.2f%n",
                    (i + 1), totalPerRespondent / survey[i].length);
        }

        System.out.println("\nAverage Score of Each Question:");

        for (int j = 0; j < survey[0].length; j++) {
            double totalPerQuestion = 0;

            for (int i = 0; i < survey.length; i++) {
                totalPerQuestion += survey[i][j];
            }

            System.out.printf("Question %d: %.2f%n",
                    (j + 1), totalPerQuestion / survey.length);
        }

        double overallAverage = (double) totalOverall /
                (numRespondent * numQuestion);

        System.out.printf("\nOverall Average Score: %.2f%n", overallAverage);

        sc.close();
    }
}
