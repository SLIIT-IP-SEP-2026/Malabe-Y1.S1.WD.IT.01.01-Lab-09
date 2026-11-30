import java.util.Scanner;

public class IT26101970Lab9Q1{

    public static void main(String [] args){

        // Create Scanner input
        Scanner input = new Scanner (System.in);

        // Declaring arrays and variables
        double values[] = new double[3];
        double roots[] = new double[2];
        double d;

        // Capturing user inputs
        System.out.print("Enter value a: ");
        values[0] = input.nextDouble();

        System.out.print("Enter value b: ");
        values[1] = input.nextDouble();

        System.out.print("Enter value c: ");
        values[2] = input.nextDouble();

        // Calculating discriminant
        d = Math.pow(values[1], 2) - 4 * values[0] * values[2];

        // Checking the conditions
        if (values[0] == 0) {
            System.out.println("Not a quadratic equation.");
        }
        else if (d >= 0) {

            roots[0] = (-values[1] + Math.sqrt(d))
                    / (2 * values[0]);

            roots[1] = (-values[1] - Math.sqrt(d))
                    / (2 * values[0]);

            if (d > 0) {
                System.out.println("Roots are real and different :");
            }
            else {
                System.out.println("Roots are real and equal :");
            }

            System.out.println(" ");
            // Printing roots using a loop
            for (int i = 0; i < roots.length; i++) {

                System.out.printf("Root %d: %.2f%n",
                        i + 1, roots[i]);
            }
        }
        else {
            System.out.println("Roots are not real.");
        }

    }
}