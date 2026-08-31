class Animal {
    String name = "Animal";
    int age;
    
    public Animal(int age) {
        this.age = age;
        System.out.println("Animal constructor called");
    }
    
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
    
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Dog extends Animal {
    String name = "Dog";
    
    public Dog(int age, String name) {
        super(age);  // 3. Call parent constructor
        this.name = name;
        System.out.println("Dog constructor called");
    }
    
    @Override
    public void makeSound() {
        System.out.println("Dog barks");
        super.makeSound();  // 2. Call parent method
    }
    
    public void displayInfo() {
        System.out.println("\n--- Super Keyword Example ---\n");
        System.out.println("1. Access parent variable:");
        System.out.println("   super.name = " + super.name);
        System.out.println("   this.name = " + name);
        
        System.out.println("\n2. Call parent method:");
        super.display();
        
        System.out.println("\n3. Call overridden method:");
        makeSound();
    }
}

public class SuperKeywordExample {
    public static void main(String[] args) {
        Dog dog = new Dog(3, "Buddy");
        dog.displayInfo();
    }
}