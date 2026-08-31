public class ArrayExample {
    public static void main(String[] args) {
        // 1. Declaration
        int[] numbers;
        
        // 2. Declaration and initialization in one line
        int[] scores = {85, 92, 78, 90, 88};
        
        // 3. With new keyword
        int[] values = new int[3];
        values[0] = 10;
        values[1] = 20;
        values[2] = 30;
        
        System.out.println("--- Array Example ---\n");
        System.out.println("Second element of scores (index 1): " + scores[1]);
        
        System.out.println("\nAll scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("scores[" + i + "] = " + scores[i]);
        }
        
        System.out.println("\nUsing enhanced for loop:");
        for (int score : scores) {
            System.out.print(score + " ");
        }
        System.out.println();
        
        System.out.println("\nArray length: " + scores.length);
        System.out.println("\nSecond element accessed: scores[1] = " + scores[1]);
    }
}