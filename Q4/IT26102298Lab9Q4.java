import java.util.Scanner;
public class IT26102298Lab9Q4 {
	
	public static double calFinalMark(double assignmentMark, double examMark){
		return (assignmentMark * 0.30) + (examMark * 0.70);
	}
	
	public static char findgrades(double mark) {
	if (mark >= 75) {
		return 'A';
	}else if (mark >= 60){
		return 'B';
	}else if (mark >= 50){
		return 'c';
	}else{
		return 'F';
	}
	}
	
    public static void main(String[] args) {
	    scanner = new scanner(System.in);
		
		String[] names = new String[5];
		double[] finalMarks = new double[5];
		char[] grades = scanner.next();
		
		for(int i =0; i<5;i++) {
			System.out.print("Enter Name of Student" + (i+1)+";");
			names[i] = scanner.next();
			
			System.out.print("Enter Assigment mark(out of 100) for " + names[i]+";");
			double assignmentMark = scanner.nextDouble();
			
			System.out.print("Enter Exam Paper Mark(out of 100) for " + names[i] + ";");
			double examMark = scanner.nextDouble();
			System.out.println();
			
			finalMarks[i] = calcFinalMark(assingmentMark,examMark);
			grades[i] = findGrades(finalMarks[i]);
		}
		
			System.out.printf("%-15s %-15s %-10s\n" , "Name","Final Mark","Grade");
			
			for(int i= 0; i<5;i++) { 
			printDetails(names[i],finalMarks[i],grades[i]);
			
			}
			scanner.close();
}
}

		
			