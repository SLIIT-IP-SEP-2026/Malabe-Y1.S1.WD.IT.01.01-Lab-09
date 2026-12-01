import java.util.Scanner;

public class IT26102608Lab9Q4{

    public static void main(String[] args){
    
        Scanner input = new Scanner(System.in);
        
        String namesArray[] = new String [5];
        char gradesArray[] = new char [5];
        double finalMarks[] = new double [5];
        
        for(int i=0; i<5; i++){
            System.out.print("Enter Name of Student " + (i+1) + " : ");
            namesArray[i] = input.next();
            System.out.print("Enter Assignment Mark (out of 100) for " + namesArray[i] +": ");
            double assignMark = input.nextDouble();
            System.out.print("Enter Exam Paper Mark (out of 100) for " + namesArray[i] +": ");
            double paperMark = input.nextDouble();
            System.out.println();
                        
            finalMarks[i] = calcFinalMark(assignMark, paperMark);
            gradesArray[i] = findGrades(finalMarks[i]);
        }
        System.out.println("Name\tFinal Mark\tGrade");
        for(int j=0; j<5; j++){
            printDetails(namesArray[j], finalMarks[j], gradesArray[j]);
        }
    }
    
    public static double calcFinalMark(double assignMark, double paperMark){
        return (assignMark*0.3) + (paperMark*0.70);
    }
    
    public static char findGrades(double finalMark){
        char grade;
        if(finalMark >= 75){
            grade = 'A';
        }
        else if(finalMark >= 60){
            grade = 'B';
        }
        else if(finalMark >= 50){
            grade = 'C';
        }
        else{
            grade = 'F';
        }
        return grade;
    }
    
    public static void printDetails(String name, double finalMark, char grade){
        System.out.printf("%s \t %.2f \t\t %c\n", name, finalMark, grade);
    }
}