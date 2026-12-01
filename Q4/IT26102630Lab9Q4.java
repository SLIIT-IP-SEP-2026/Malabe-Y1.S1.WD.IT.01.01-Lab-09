import java.util.Scanner;

public class IT26102630Lab9Q4 {

    // Method to calculate final mark
    public static double calcFinalMark(double assignmentMark, double examMark) {
		
        return (assignmentMark * 0.30) + (examMark * 0.70); // Return the value
    }

    // Method to determine grade based on final mark
    public static char findGrades(double mark) {
        if (mark >= 75) {
            return 'A';
			
        }
		
		else if (mark >= 60) {
            return 'B';
			
        } 
		
		else if (mark >= 50) {
            return 'C';
			
        } 
		
		else {
            return 'F';
			
        }
		
    }

    // Method to print 
    public static void printDetails(String name, double finalMark, char grade) {
        System.out.println(name + "\t\t" + finalMark + "\t\t" + grade);
    }

    // Main method
    public static void main(String[] args) {
		
        // Create a Scanner object
        Scanner input = new Scanner(System.in);

        // Create arrays to store details for all 5 students
        String[] names = new String[5];
        double[] finalMarks = new double[5];
        char[] grades = new char[5];

        // Get inputs and calculate marks
        for (int i = 0; i < 5; i++) {
            // Student's name
            System.out.print("Enter Name of Student " + (i + 1) + ": ");
            names[i] = input.next();

            // Student's assignment mark
            System.out.print("Enter Assignment Mark (out of 100) for " + names[i] + ": ");
            double assignmentMark = input.nextDouble();

            // Student's exam mark
            System.out.print("Enter Exam Paper Mark (out of 100) for " + names[i] + ": ");
            double examMark = input.nextDouble();
            
            System.out.println();

            // Calculate and store the final mark
            finalMarks[i] = calcFinalMark(assignmentMark, examMark);
			
            // Determine and store the grade
            grades[i] = findGrades(finalMarks[i]);
			
        }

        // Print the table column headers
        System.out.println("Name\t\tFinal Mark\tGrade");

        // Print each student's details
        for (int i = 0; i < 5; i++) {
            printDetails(names[i], finalMarks[i], grades[i]);
			
        }
       
    }
}