public class IfElseSwitch {
    public static void main(String[] args) {
        int day = 3;
        int score = 85;
        
        // if-else example
        System.out.println("--- if-else Example ---");
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }
        
        // switch example
        System.out.println("\n--- switch Example ---");
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            default:
                System.out.println("Weekend or invalid day");
        }
        
        System.out.println("\nDifferences:");
        System.out.println("1. if-else: boolean conditions, switch: equality checking");
        System.out.println("2. if-else: complex conditions, switch: simple values");
        System.out.println("3. if-else: range checking, switch: discrete values");
        System.out.println("4. if-else: any data type, switch: limited data types");
    }
}