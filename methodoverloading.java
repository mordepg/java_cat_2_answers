public class MethodOverloading {
    // Same method name, different parameters
    
    // 1. Two int parameters
    public int add(int a, int b) {
        return a + b;
    }
    
    // 2. Three int parameters
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
    // 3. Double parameters
    public double add(double a, double b) {
        return a + b;
    }
    
    // 4. Int and Double parameters
    public double add(int a, double b) {
        return a + b;
    }
    
    // 5. String parameters (concatenation)
    public String add(String a, String b) {
        return a + b;
    }
    
    public static void main(String[] args) {
        MethodOverloading calc = new MethodOverloading();
        
        System.out.println("--- Method Overloading ---\n");
        System.out.println("add(5, 10): " + calc.add(5, 10));
        System.out.println("add(5, 10, 15): " + calc.add(5, 10, 15));
        System.out.println("add(5.5, 10.5): " + calc.add(5.5, 10.5));
        System.out.println("add(5, 10.5): " + calc.add(5, 10.5));
        System.out.println("add(\"Hello \", \"World\"): " + calc.add("Hello ", "World"));
    }
}