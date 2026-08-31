public class AssignmentVsEquality {
    public static void main(String[] args) {
        int a = 5;  // Assignment operator
        int b = 5;
        
        System.out.println("--- Assignment (=) vs Equality (==) ---\n");
        System.out.println("a = " + a + ", b = " + b);
        
        // Equality comparison
        System.out.println("\nEquality (==) check:");
        System.out.println("a == b: " + (a == b));
        
        // Assignment
        System.out.println("\nAssignment (=) example:");
        a = 10;
        System.out.println("After a = 10, a = " + a);
        
        // Practical example
        int age = 18;
        boolean isAdult = (age >= 18);  // Assignment to boolean
        
        System.out.println("\nPractical Example:");
        System.out.println("Age: " + age);
        System.out.println("isAdult: " + isAdult);
        
        if (age == 18) {
            System.out.println("You are exactly 18 years old");
        }
    }
}