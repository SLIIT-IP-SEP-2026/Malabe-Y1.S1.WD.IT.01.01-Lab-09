import java.util.Scanner;

public class IT26102630Lab9Q2 {

    // Create a method to take radius and return the area of the circle
    public static double circleArea(double radius) {
        
        return Math.PI * Math.pow(radius, 2); // Return the result
    }

    public static void main(String[] args) {
		
        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // Get user inputs for radius
        System.out.print("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();

        // Call the circleArea() method and store the returned value
        double area = circleArea(radius);

        // Display the Area
        System.out.println("The area of the circle with radius " + radius + " is: " + area);
        
    }
	
}