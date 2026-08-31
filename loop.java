public class LoopComparison {
    public static void main(String[] args) {
        System.out.println("--- While vs Do-While Loop ---\n");
        
        // While loop - checks condition first
        System.out.println("While Loop:");
        int count = 5;
        while (count < 5) {
            System.out.println("While iteration: " + count);
            count++;
        }
        System.out.println("While loop ended (0 iterations)");
        
        // Do-while loop - executes first, then checks
        System.out.println("\nDo-While Loop:");
        int number = 5;
        do {
            System.out.println("Do-While iteration: " + number);
            number++;
        } while (number < 5);
        System.out.println("Do-While ended (1 iteration)");
        
        System.out.println("\nDifferences:");
        System.out.println("1. While: checks condition first, Do-While: executes first");
        System.out.println("2. While: 0 or more iterations, Do-While: 1 or more");
        System.out.println("3. While: condition at start, Do-While: condition at end");
    }
}