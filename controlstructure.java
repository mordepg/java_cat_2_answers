public class ControlStructures {
    public static void main(String[] args) {
        // 1. Sequential (default)
        System.out.println("--- Sequential ---");
        System.out.println("Step 1");
        System.out.println("Step 2");
        System.out.println("Step 3");
        
        // 2. Selection/Decision
        System.out.println("\n--- Selection ---");
        int score = 75;
        if (score >= 60) {
            System.out.println("Passed");
        } else {
            System.out.println("Failed");
        }
        
        // 3. Iteration/Looping
        System.out.println("\n--- Iteration (for loop) ---");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
        }
        
        // Additional selection - switch
        System.out.println("\n--- Selection (switch) ---");
        int day = 3;
        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            default: System.out.println("Weekend");
        }
        
        // Additional iteration - while
        System.out.println("\n--- Iteration (while loop) ---");
        int count = 0;
        while (count < 3) {
            System.out.println("Count: " + count);
            count++;
        }
    }
}