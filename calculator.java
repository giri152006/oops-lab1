// Define a class named Calculator
public class calculator {
    // Number variables
    int num1;
    int num2;

    // Method (function) to add two numbers
    public int addNumbers() {
        return num1 + num2;
    }

    // Main method to run the program
    public static void main(String[] args) {
        // Create an object of Calculator class
        calculator calc = new calculator();

        // Assign values to number variables
        calc.num1 = 10;
        calc.num2 = 20;

        // Call the function using the object and store the result
        int result = calc.addNumbers();

        // Print the result
        System.out.println("Sum of " + calc.num1 + " and " + calc.num2 + " is: " + result);
    }
}
