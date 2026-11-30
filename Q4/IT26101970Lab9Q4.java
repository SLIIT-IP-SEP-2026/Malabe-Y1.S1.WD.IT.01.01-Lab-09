import java.util.Scanner;

public class IT26101970Lab9Q4{

    // Method to calculate the final mark
    public static double calcFinalMark(double assignment, double exam) {

        double finalMark;

        finalMark = (assignment * 30 + exam * 70) / 100;

        return finalMark;
    }

    // Method to find the grade
    public static char findGrades(double finalMark) {

        if (finalMark >= 75) {
            return 'A';
        }
        else if (finalMark >= 60) {
            return 'B';
        }
        else if (finalMark >= 50) {
            return 'C';
        }
        else {
            return 'F';
        }
    }

    // Method to print student details
    public static void printDetails(String name, double finalMark, char grade) {

        System.out.printf("%-15s %-15.2f %c%n", name, finalMark, grade);
    }

    // Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declaring arrays
        String names[] = new String[5];
        double assignmentMarks[] = new double[5];
        double examMarks[] = new double[5];
        double finalMarks[] = new double[5];
        char grades[] = new char[5];

        // Capturing student details
        for (int i = 0; i < 5; i++) {

            System.out.print("Enter Name of Student " + (i + 1) + ": ");
            names[i] = input.nextLine();

            System.out.print("Enter Assignment Mark (out of 100) for " + names[i] + ": ");
            assignmentMarks[i] = input.nextDouble();

            System.out.print("Enter Exam Paper Mark (out of 100) for " + names[i] + ": ");
            examMarks[i] = input.nextDouble();

            input.nextLine();

            // Calling methods
            finalMarks[i] = calcFinalMark(assignmentMarks[i], examMarks[i]);

            grades[i] = findGrades(finalMarks[i]);

            System.out.println();
        }

        // Printing table headings
        System.out.printf("%-15s %-15s %s%n", "Name", "Final Mark", "Grade");

        // Displaying student details
        for (int i = 0; i < 5; i++) {

            printDetails(names[i], finalMarks[i], grades[i]);
        }

    }
}