package week16;
import java.util.Scanner;
public class Experiment2 {

    public static int calculatePower(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * calculatePower(x, y - 1));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number, exponent;
        System.out.print("Number to calculate: ");
        number = sc.nextInt();
        System.out.print("Expoonent: ");
        exponent = sc.nextInt();

        System.out.println(calculatePower(number, exponent));
    }
}