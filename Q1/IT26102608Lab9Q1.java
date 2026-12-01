import java.util.Scanner;

public class IT26102608Lab9Q1{

    public static void main(String[] args){
    
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter value a : ");
        double a = input.nextDouble();
        
        System.out.print("Enter value b : ");
        double b = input.nextDouble();
        
        System.out.print("Enter value c : ");
        double c = input.nextDouble();
        
        System.out.println("\nRoots are real and different :");
        
        System.out.println("Root 1 : " + (-b+(Math.sqrt(Math.pow(b,2)-(4*a*c))))/(2*a));
        System.out.println("Root 2 : " + (-b-(Math.sqrt(Math.pow(b,2)-(4*a*c))))/(2*a));
        
        input.close();
    }
}