// Implement the above program with try catch loop in Java

public class problem1 {
    public static void main(String[] args) {
        System.out.println("Program Started");

        try {
            int num1 = 10;
            int num2 = 0;   // risky, division by zero
            int result = num1 / num2; 

            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed!");
        }
        catch (Exception e) {
            System.out.println("Some other error: " + e);
        }
        finally {
            System.out.println("Finally block always runs!");
        }

        System.out.println("Program Ended");
    }
}
