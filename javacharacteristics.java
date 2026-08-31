class Student {
    private String name;
    private int age;
    
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class JavaCharacteristics {
    public static void main(String[] args) {
        System.out.println("--- Java Characteristics ---\n");
        
        // 1. Platform Independent
        System.out.println("1. Platform Independent");
        System.out.println("   - Java bytecode runs on any JVM");
        
        // 2. Object-Oriented
        System.out.println("\n2. Object-Oriented");
        Student student = new Student("John", 20);
        student.display();
        
        // 3. Robust - Strong typing and exception handling
        System.out.println("\n3. Robust - Exception Handling");
        try {
            int[] numbers = {1, 2, 3};
            System.out.println("Accessing index 2: " + numbers[2]);
            // System.out.println(numbers[5]); // Would throw exception
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // 4. Garbage Collection - Automatic memory management
        System.out.println("\n4. Automatic Garbage Collection");
        System.out.println("   - Memory is managed automatically");
        
        System.out.println("\nJava Characteristics:");
        System.out.println("✅ Platform Independent");
        System.out.println("✅ Object-Oriented");
        System.out.println("✅ Robust/Strongly Typed");
        System.out.println("✅ Garbage Collected");
    }
}