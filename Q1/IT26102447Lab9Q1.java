import java.util.Scanner;

public class IT26102447Lab9Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double a, b, c;
        double discriminant, root1, root2;

        System.out.print("Enter value a: ");
        a = input.nextDouble();

        System.out.print("Enter value b: ");
        b = input.nextDouble();

        System.out.print("Enter value c: ");
        c = input.nextDouble();

        System.out.println();

        // Calculate discriminant: b^2 - 4ac
        discriminant = Math.pow(b, 2) - (4 * a * c);

        if (discriminant > 0) {
            System.out.println("Roots are real and different : ");
            root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("Root 1: " + String.format("%.2f", root1));
            System.out.println("Root 2: " + String.format("%.2f", root2));
        } else if (discriminant == 0) {
            System.out.println("Roots are real and equal : ");
            root1 = -b / (2 * a);
            System.out.println("Root 1: " + String.format("%.2f", root1));
            System.out.println("Root 2: " + String.format("%.2f", root1));
        } else {
            System.out.println("Roots are imaginary / complex");
        }
    }
}