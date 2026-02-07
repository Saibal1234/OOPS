
// Implement a program to handle an exception and move on java


public class problem2 {
    public static void main(String[] args) {
        System.out.println("Program Started");

        try {
            int num1 = 10;
            int num2 = 0;   // risky, will throw exception
            int result = num1 / num2; 

            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception caught: Division by zero is not allowed!");
        }

        // Program continues after handling exception
        System.out.println("Now program is moving on...");

        int a = 5, b = 2;
        int sum = a + b;
        System.out.println("Sum of " + a + " and " + b + " = " + sum);

        System.out.println("Program Ended");
    }
}
