public class IT26102608Lab9Q3{
    public static void main(String[] args){
    
        System.out.println("Result of (3 * 4 + 5 * 7)\u00B2\t:" + square(add(multiply(3, 4), multiply(5, 7))));
        System.out.println("Result of (4 + 7)\u00B2 + (8 + 3)\u00B2\t:" + add(square(add(4, 7)), square(add(8, 3))));
    }
    public static int add(int n1, int n2){
        return n1+n2;
    }
    public static int multiply(int n1, int n2){
        return n1*n2;
    }
    public static int square(int n){
        return n*n;
    }
}