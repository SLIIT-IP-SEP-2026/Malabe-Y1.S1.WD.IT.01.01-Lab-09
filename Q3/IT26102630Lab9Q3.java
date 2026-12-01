public class IT26102630Lab9Q3 {
	
    // Method to add two integers and return the sum
    public static int add(int a, int b) {
		
        return a + b;
    }

    // Method to multiply two integers and return the product
    public static int multiply(int a, int b) {
		
        return a * b;
    }

    // Method to multiply an integer by itself and return its square
    public static int square(int num) {
		
        return num * num;
    }

    public static void main(String[] args) {
        
        int part1 = multiply(3, 4);
        
        int part2 = multiply(5, 7);
        
        int sum1 = add(part1, part2);
        
        int result1 = square(sum1);
		
        int term1 = square(add(4, 7));
        
        int term2 = square(add(8, 3));
		
        int result2 = add(term1, term2);

        // Display both results
        System.out.println("Result of (3 * 4 + 5 * 7)^2 : " + result1);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 : " + result2);
		
    }
	
}