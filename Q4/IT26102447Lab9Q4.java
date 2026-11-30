import java.util.Scanner;

public class IT26102447Lab9Q4 {
    public static void main(String[] args) {
		
		//Create a scanner object for input
        Scanner input = new Scanner(System.in);
		
		// Create 1D String array
		String[] names = new String[5];
		
		//create 1D double array
		double assignmentMarks[] = new double[5];
        double examMarks[] = new double[5];
        double finalMarks[] = new double[5];
        String grades[] = new String[5];
		
		 

		// Input for 5 students
        for (int i = 0; i < 5; i++) {
            System.out.println();

            System.out.print("Enter name of students " + (i + 1) + ": ");
            names[i] = input.nextLine();

            System.out.print("Enter assignment marks (out of 100) for " + names[i] + ": ");
            assignmentMarks[i] = input.nextDouble();
            input.nextLine(); // skip reading new line character

            System.out.print("Enter exam paper marks (out of 100) for " + names[i] + ": ");
            examMarks[i] = input.nextDouble();
            input.nextLine(); // skip reading new line character by scanner

            // Calculate final marks and grade
            finalMarks[i] = calcFinalMark(assignmentMarks[i], examMarks[i]);
            grades[i] = finalGrades(finalMarks[i]); // call 'finalGrades' Method
        }
        System.out.println();

        // Print the headers
        System.out.println("Name\t\tFinal Mark\tGrade");

        // Print details of each student
        for (int i = 0; i < 5; i++) {
            // call 'printDetails' Methods
            printDetails(names[i], finalMarks[i], grades[i]);
        }
    }

    // Method to calculate the final marks
    public static double calcFinalMark(double assignmentMarks, double examMarks) {
        return (assignmentMarks * 0.3 + examMarks * 0.7); // 30% assignment, 70% exam
    }

    // Method to find grade
    public static String finalGrades(double finalMarks) {
        if (finalMarks >= 75) {
            return "A";
        } else if (finalMarks >= 60) {
            return "B";
        } else if (finalMarks >= 50) {
            return "C";
        } else if (finalMarks >= 40) {
            return "D";
        } else {
            return "F";
        }
    }

    // Method to print details
    public static void printDetails(String name, double finalMarks, String grade) {
        System.out.println(name + "\t\t" + String.format("%.2f", finalMarks) + "\t\t" + grade);
    }
}