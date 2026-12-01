public class IT26102472Lab9Q3 {
     public static void main(String[] args) {

        static int add(int a, int b) {
            return a + b;
        }

        static int multiply(int a, int b) {
            return a * b;
        }

        static int square(int n) {
            return n * n;
        }

   

            int result1 = square(add(multiply(3, 4), multiply(5, 7)));
            int result2 = square(add(4, 7)) + square(add(8, 3));

            System.out.println("Result of (3 * 4 + 5 * 7)^2 : " + result1);
            System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 : " + result2);
    }
}
