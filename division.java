public class DivisionExample {
    public static void main(String[] args) {
        int x = 15;
        int y = 4;
        
        System.out.println("x = " + x + ", y = " + y);
        System.out.println("x / y = " + (x / y));  // Output: 3
        System.out.println("x % y = " + (x % y));  // Output: 3
        
        // Explanation
        System.out.println("\nExplanation:");
        System.out.println("15 / 4 = 3 (integer division truncates decimal)");
        System.out.println("15 % 4 = 3 (remainder of 15 divided by 4)");
    }
}