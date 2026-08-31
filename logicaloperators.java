public class LogicalOperators {
    public static void main(String[] args) {
        int age = 25;
        boolean isStudent = true;
        boolean hasLicense = false;
        double balance = 100.0;
        
        System.out.println("--- Logical AND (&&) vs OR (||) ---\n");
        
        // 1. AND (&&) - both must be true
        System.out.println("AND (&&) - both must be true:");
        System.out.println("age >= 18 && isStudent: " + (age >= 18 && isStudent));
        System.out.println("age >= 18 && hasLicense: " + (age >= 18 && hasLicense));
        
        // 2. OR (||) - at least one must be true
        System.out.println("\nOR (||) - at least one must be true:");
        System.out.println("hasLicense || balance > 50: " + (hasLicense || balance > 50));
        System.out.println("hasLicense || balance > 200: " + (hasLicense || balance > 200));
        
        // 3. Short-circuiting
        System.out.println("\nShort-circuiting:");
        int x = 5;
        boolean result1 = (x > 10) && (x++ > 0);
        System.out.println("result1: " + result1 + ", x = " + x);
        
        boolean result2 = (x > 0) || (x++ > 0);
        System.out.println("result2: " + result2 + ", x = " + x);
        
        // 4. Truth tables
        System.out.println("\nTruth Tables:");
        System.out.println("AND (&&): true && true = true, true && false = false");
        System.out.println("OR (||): true || true = true, true || false = true, false || false = false");
    }
}