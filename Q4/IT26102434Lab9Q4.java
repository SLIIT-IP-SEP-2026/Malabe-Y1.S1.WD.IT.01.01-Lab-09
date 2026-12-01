
import java.util.Scanner;

public class IT26102434Lab9Q4 {

    
    public static double calcFinalMark(double assignmentMark, double examMark) {

        return (assignmentMark * 0.3) + (examMark * 0.7);
    }

    public static char findGrades(double finalMark) {

        if(finalMark >= 75) {
            return 'A';
        }
        else if(finalMark >= 60) {
            return 'B';
        }
        else if(finalMark >= 50) {
            return 'C';
        }
        else {
            return 'F';
        }
    }

    
    public static void printDetails(String name, double finalMark, char grade) {

        System.out.println(name + "\t\t" + finalMark + "\t\t" + grade);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = new String[5];
        double[] assignmentMarks = new double[5];
        double[] examMarks = new double[5];
        double[] finalMarks = new double[5];
        char[] grades = new char[5];

        // Input details of 5 students
        for(int i = 0; i < 5; i++) {

            System.out.print("Enter Name of Student " + (i + 1) + ": ");
            names[i] = input.nextLine();

            System.out.print("Enter Assignment Mark: ");
            assignmentMarks[i] = input.nextDouble();

            System.out.print("Enter Exam Mark: ");
            examMarks[i] = input.nextDouble();

            input.nextLine();

            finalMarks[i] = calcFinalMark(assignmentMarks[i], examMarks[i]);

            grades[i] = findGrades(finalMarks[i]);
        }

        
        System.out.println("\nName\t\tFinal Mark\tGrade");

        for(int i = 0; i < 5; i++) {

            printDetails(names[i], finalMarks[i], grades[i]);
        }
    }
}