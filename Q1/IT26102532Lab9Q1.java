import java.util.Scanner;

public class IT26102532Lab9Q1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter value for a: ");
        double a = scanner.nextDouble();

        System.out.print("Enter value for b: ");
        double b = scanner.nextDouble();

        System.out.print("Enter value for c: ");
        double c = scanner.nextDouble();

        double discriminant = Math.pow(b, 2) - (4 * a * c);

        double x1 = (-b - Math.sqrt(discriminant)) / (2 * a);
        double x2 = (-b + Math.sqrt(discriminant)) / (2 * a);

        System.out.println("x = " + x1);
        System.out.println("x = " + x2);

        scanner.close();
    }
}