import java.util.Scanner;

public class ScannerExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Console Input with Scanner ---\n");
        
        // Reading a string (entire line)
        System.out.print("Enter your full name: ");
        String fullName = scanner.nextLine();
        
        // Reading a string (single word)
        System.out.print("Enter your city: ");
        String city = scanner.next();
        
        // Reading an integer
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        // Reading a double
        System.out.print("Enter your GPA: ");
        double gpa = scanner.nextDouble();
        
        // Reading a boolean
        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();
        
        // Display all input
        System.out.println("\n--- User Information ---");
        System.out.println("Full Name: " + fullName);
        System.out.println("City: " + city);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("Student: " + isStudent);
        
        scanner.close();
    }
}