package week5;
// Intentionally buggy: this will crash with ArrayIndexOutOfBoundsException.
public class ArrayIndexDebug {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("=== BUG 1 ===");
        // BUG: <= lets i reach 5. FIX: use <
        for (int i = 0; i <= numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        System.out.println("\n=== BUG 2 ===");
        // BUG: index 5 is out of bounds. FIX: numbers.length - 1
        System.out.println("Last element: " + numbers[5]);

        System.out.println("\n=== BUG 3 ===");
        // BUG: index -1 is invalid. FIX: use 0
        System.out.println("First element: " + numbers[-1]);
    }
}

