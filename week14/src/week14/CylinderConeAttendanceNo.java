package week14;
import java.util.Scanner;
public class CylinderConeAttendanceNo {

    static double circleArea(double r) {
        return Math.PI * r * r;
    }
    static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }
    static double cylinderSurfaceArea(double r, double h) {
        return 2 * Math.PI * r * (r + h);
    }
    static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SOLID GEOMETRY =====");
            System.out.println("1. Circle Area");
            System.out.println("2. Cylinder Volume");
            System.out.println("3. Cylinder Surface Area");
            System.out.println("4. Cone Volume");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();

                System.out.print("Enter height: ");
                double h = sc.nextDouble();

                switch (choice) {
                    case 1:
                        System.out.println("Circle Area: " + circleArea(r));
                        break;
                    case 2:
                        System.out.println("Cylinder Volume: " + cylinderVolume(r, h));
                        break;
                    case 3:
                        System.out.println("Cylinder Surface Area: " + cylinderSurfaceArea(r, h));
                        break;
                    case 4:
                        System.out.println("Cone Volume: " + coneVolume(r, h));
                        break;
                }
            }

        } while (choice != 0);

        sc.close();
    }
}