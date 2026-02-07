// Implement nested try clauses in java

public class problem3 {
    public static void main(String[] args) {
        System.out.println("Program Started");

        try {
            // Outer try block
            int[] arr = {10, 20, 30};

            System.out.println("Outer try block running...");

            try {
                // Inner try block
                int result = arr[5] / 0;  // Two problems: index out of range & division by zero
                System.out.println("Result: " + result);
            }
            catch (ArithmeticException e) {
                System.out.println("Inner catch: Division by zero!");
            }

            System.out.println("This line after inner try-catch still runs...");

        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: Array index out of bounds!");
        }

        System.out.println("Program Ended");
    }
}
