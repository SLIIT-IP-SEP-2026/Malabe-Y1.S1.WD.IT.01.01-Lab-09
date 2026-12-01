import java.util.Scanner;

public class IT26102608Lab9Q2{

    public static void main(String[] args){
    
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the radius of the circle: ");
        double radius = input.nextDouble();
        
        circleArea(radius);
        
    }
    public static void circleArea(double radius){
        double area = radius * radius * Math.PI;
        System.out.println("The area of the circle with radius " + radius + " is: " + area);
    }
}