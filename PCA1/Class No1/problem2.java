// WAP to use command-line arguments in a java program. 

public class problem2 {
    public static void main(String[] args) {
        
        if (args.length == 0) {
            System.out.println("No command-line arguments provided.");
        } else {
            System.out.println("Command-line arguments are:");
            // Loop through all arguments and print them
            for (int i = 0; i < args.length; i++) {
                System.out.println("Argument " + (i + 1) + ": " + args[i]);
            }
        }
    }
}


