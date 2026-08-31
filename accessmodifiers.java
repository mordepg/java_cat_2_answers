public class AccessModifiersExample {
    public String publicField = "Public - accessible everywhere";
    protected String protectedField = "Protected - accessible in package and subclasses";
    String defaultField = "Default - accessible only in this package";
    private String privateField = "Private - accessible only in this class";
    
    public void publicMethod() {
        System.out.println("Public method");
        System.out.println("Can access privateField inside the class: " + privateField);
    }
    
    protected void protectedMethod() {
        System.out.println("Protected method");
    }
    
    void defaultMethod() {
        System.out.println("Default method");
    }
    
    private void privateMethod() {
        System.out.println("Private method");
    }
    
    public static void main(String[] args) {
        AccessModifiersExample example = new AccessModifiersExample();
        
        System.out.println("--- Access Modifiers ---\n");
        System.out.println("publicField: " + example.publicField);
        System.out.println("protectedField: " + example.protectedField);
        System.out.println("defaultField: " + example.defaultField);
        System.out.println("privateField: " + example.privateField);
        
        System.out.println("\nModifier Visibility:");
        System.out.println("public    → All classes (everywhere)");
        System.out.println("protected → Same package + subclasses");
        System.out.println("default   → Same package only");
        System.out.println("private   → Same class only");
    }
}