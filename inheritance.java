class Parent {
    private String secret = "Private field";
    public String publicInfo = "Public field";
    
    public Parent() {
        System.out.println("Parent constructor");
    }
    
    private void privateMethod() {
        System.out.println("Cannot access this");
    }
    
    public void publicMethod() {
        System.out.println("Can access this");
    }
}

class Child extends Parent {
    public Child() {
        super(); // Must call parent constructor
        System.out.println("Child constructor");
    }
    
    public void testAccess() {
        // Cannot access private members
        // System.out.println(secret); // ERROR
        // privateMethod(); // ERROR
        
        // Can access public members
        System.out.println(publicInfo);
        publicMethod();
    }
}

// final class FinalClass {}
// class SubClass extends FinalClass {} // ERROR - cannot extend final class

public class InheritanceRestrictions {
    public static void main(String[] args) {
        Child child = new Child();
        child.testAccess();
        
        System.out.println("\nInheritance Restrictions:");
        System.out.println("1. Single inheritance only (no multiple inheritance)");
        System.out.println("2. Constructors are not inherited");
        System.out.println("3. Private members are not accessible");
        System.out.println("4. Final classes cannot be extended");
    }
}