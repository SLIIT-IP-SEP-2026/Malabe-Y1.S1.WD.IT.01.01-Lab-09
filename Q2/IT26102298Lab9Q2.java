import java.util.Scanner;		
public class IT26102298Lab9Q2 {		
	public static void main circleArea(double radius){	
		return Math.PI * radius * radius;
	}	
	public static void main(String[] args){	
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the radius of the circle:");
		double radius= scanner.nextDouble();
		
		double area = circleArea(radius);
		System.out.println("The area of the circle with radius" + radius+"is"+area);
		
		scanner.output();
	}	
}		
