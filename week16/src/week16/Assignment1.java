package week16;
import java.util.Scanner;
public class Assignment1 {
    
    static int calculateOddRecursive(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n - 1) + calculateOddIterative(n - 1);
        }
    }

    static int calculateOddIterative(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + (2 * i - 1);
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter N: ");
        n = sc.nextInt();

        int recursiveResult;
        int iterativeResult;

        recursiveResult = calculateOddRecursive(n);
        iterativeResult = calculateOddIterative(n);
    }
}
