import java.util.Scanner;

public class IT26101227Lab9Q1 {

	public static void main(String[] args){
		
		double a, b, c;
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter value a: ");
		a = input.nextDouble();
		
		System.out.print("Enter value b: ");
		b = input.nextDouble();	
		
		System.out.print("Enter value c: ");
	    c = input.nextDouble();
		
		double d = Math.sqrt(Math.pow(b, 2) - 4 * a * c);
        double root1 = (-b + d) / (2 * a);
        double root2 = (-b - d) / (2 * a);

		System.out.println("Roots are real and different: ");
		System.out.printf("Root 1: %.2f%n", root1);
        System.out.printf("Root 2: %.2f%n", root2);
	}
}