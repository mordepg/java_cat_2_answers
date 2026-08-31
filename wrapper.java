public class WrapperExample {
    public static void main(String[] args) {
        // Integer wrapper class
        int primitiveInt = 100;
        Integer wrapperInt = Integer.valueOf(primitiveInt);  // Boxing
        int unwrapped = wrapperInt.intValue();               // Unboxing
        
        // Auto-boxing and Auto-unboxing
        Integer autoBoxed = 200;
        int autoUnboxed = autoBoxed;
        
        // Utility methods
        String numberStr = "456";
        int parsedNumber = Integer.parseInt(numberStr);
        
        System.out.println("Wrapper Integer: " + wrapperInt);
        System.out.println("Unwrapped int: " + unwrapped);
        System.out.println("Auto-boxed: " + autoBoxed);
        System.out.println("Auto-unboxed: " + autoUnboxed);
        System.out.println("Parsed number: " + parsedNumber);
        
        // Double wrapper
        double primitiveDouble = 99.99;
        Double wrapperDouble = primitiveDouble;  // Auto-boxing
        System.out.println("Wrapper Double: " + wrapperDouble);
    }
}