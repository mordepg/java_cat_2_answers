public class OperatorExample {
    public static void main(String[] args) {
        // 1. Arithmetic Operators
        int a = 10, b = 5;
        System.out.println("Arithmetic: a + b = " + (a + b));
        System.out.println("Arithmetic: a - b = " + (a - b));
        System.out.println("Arithmetic: a * b = " + (a * b));
        System.out.println("Arithmetic: a / b = " + (a / b));
        System.out.println("Arithmetic: a % b = " + (a % b));
        
        // 2. Relational Operators
        System.out.println("\nRelational: a > b = " + (a > b));
        System.out.println("Relational: a < b = " + (a < b));
        System.out.println("Relational: a == b = " + (a == b));
        System.out.println("Relational: a != b = " + (a != b));
        
        // 3. Logical Operators
        boolean x = true, y = false;
        System.out.println("\nLogical: x && y = " + (x && y));
        System.out.println("Logical: x || y = " + (x || y));
        System.out.println("Logical: !x = " + (!x));
        
        // 4. Assignment Operators
        int c = a;
        c += b;
        System.out.println("\nAssignment: c = " + c);
    }
}