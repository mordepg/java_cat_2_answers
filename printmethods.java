public class PrintMethods {
    public static void main(String[] args) {
        System.out.println("--- print() vs println() ---\n");
        
        // print() - stays on same line
        System.out.print("Hello ");
        System.out.print("World ");
        System.out.print("Java");
        System.out.println(); // Move to next line
        
        // println() - moves to next line
        System.out.println("This is line 1");
        System.out.println("This is line 2");
        System.out.println("This is line 3");
        
        // Combined usage
        System.out.print("\nName: ");
        System.out.println("John Doe");
        System.out.print("Age: ");
        System.out.println("25");
        System.out.print("City: ");
        System.out.println("Nairobi");
    }
}