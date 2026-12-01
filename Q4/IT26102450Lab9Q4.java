import java.util.Scanner;

public class IT26102450Lab9Q4 {

    public static double calcFinalMark(double assignment,double exam) {

        return (assignment * 0.30) + (exam * 0.70);
    }

    public static String findGrades(double mark) {

        if (mark >= 75) {
            return "A";
        } else if (mark >= 60) {
            return "B";
        } else if (mark >= 50) {
            return "C";
        } else {
            return "F";
        }
    }

    public static void printDetails(String name,double finalMark,String grade) {

        System.out.printf("%-15s %-15.2f %-10s%n",name, finalMark, grade);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String name;
        double assignment, exam, finalMark;
        String grade;

        for (int i = 1; i <= 5; i++) {

            System.out.print("Enter Name of Student " + i + ": ");
            name = input.next();

            System.out.print("Enter Assignment Mark for "+ name + ": ");
            assignment = input.nextDouble();

            System.out.print("Enter Exam Paper Mark for "+ name + ": ");
            exam = input.nextDouble();

            finalMark = calcFinalMark(assignment, exam);

            grade = findGrades(finalMark);

            if (i == 1) {
                System.out.println("\nName           Final Mark     Grade");
            }

            printDetails(name, finalMark, grade);
        }

        
    }
}