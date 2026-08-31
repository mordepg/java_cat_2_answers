public class ExceptionHandlingExample {
    public static void main(String[] args) {
        System.out.println("--- Exception Handling ---\n");
        
        // 1. ArithmeticException
        System.out.println("1. ArithmeticException:");
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("   Caught: " + e.getMessage());
        }
        
        // 2. NullPointerException
        System.out.println("\n2. NullPointerException:");
        try {
            String text = null;
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("   Caught: " + e.getMessage());
        }
        
        // 3. ArrayIndexOutOfBoundsException
        System.out.println("\n3. ArrayIndexOutOfBoundsException:");
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("   Caught: " + e.getMessage());
        }
        
        // Multi-catch
        System.out.println("\n4. Multi-catch:");
        try {
            int[] arr = new int[5];
            arr[10] = 100 / 0;
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("   Caught: " + e.getClass().getSimpleName());
        }
        
        System.out.println("\nProgram continues after exceptions");
    }
}