import java.util.Scanner;

public class IT26102630Lab9Q1 {
	
    public static void main(String[] args) {
		
		// Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter value a: ");
        double a = scanner.nextDouble();

        System.out.print("Enter value b: ");
        double b = scanner.nextDouble();

        System.out.print("Enter value c: ");
        double c = scanner.nextDouble();

        double discriminant = Math.pow(b, 2) - (4 * a * c);
		
		// Check if discriminant is positive
        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("\nRoots are real and different :");
            System.out.println("Root 1: " + root1);
            System.out.println("Root 2: " + root2);
        } 
		
		// Check if discriminant is zero
		else if (discriminant == 0) {
            double root = -b / (2 * a);
            System.out.println("\nRoots are real and equal :");
            System.out.println("Root 1: " + root);
            System.out.println("Root 2: " + root);
        }
		
		// If discriminant is negative
		else {
            System.out.println("\nRoots are complex and imaginary.");
        }
		
    }
	
}