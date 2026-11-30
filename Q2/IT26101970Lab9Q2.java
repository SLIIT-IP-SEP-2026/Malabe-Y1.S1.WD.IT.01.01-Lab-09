import java.util.Scanner;

public class IT26101970Lab9Q2{

    // User-defined method
    public static double circleArea(double radius) {

        double area;

        area = Math.PI * Math.pow(radius, 2);

        return area;
    }

    // Main method
    public static void main(String[] args) {

        // Create Scanner input
        Scanner input = new Scanner(System.in);

        // Declaring variables
        double radius, result;

        // Capturing user input
        System.out.print("Enter the radius of the circle: ");
        radius = input.nextDouble();

        // Calling the circleArea method
        result = circleArea(radius);

        // Displaying the result
        System.out.println("The area of the circle with radius " + radius + " is : " + result);
    }
}