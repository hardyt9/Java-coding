import java.util.Scanner; 

public class IntroJava {
    public static void main(String[] args) {
        //prompt user for their name
        System.out.println("What is your name?");
        // create a scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        // get the name input from the user
        String name = scanner.nextLine();
    
        // Add my name and new language i am learning to the output
        System.out.println("Hello Everyone! My name is " + name);
        System.out.println("Welcome to the start of my java programming journey!");

        scanner.close();
        }
}