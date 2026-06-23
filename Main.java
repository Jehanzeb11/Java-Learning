
import java.util.Scanner;

public class Main {

    static double add(double num1, double num2) {
        return num1 + num2;
    }

    static double min(double num1, double num2) {
        return num1 - num2;
    }

    static double mul(double num1, double num2) {
        return num1 * num2;
    }

    static double div(double num1, double num2) {
        if(num2 == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return Double.NaN; // Return NaN to indicate an error
        }
        return num1 / num2;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();
        
        // scanner.nextLine(); // Consume the newline character

        System.out.print("Enter operation (+, -, *, /): ");
        String opt = scanner.next();

        if (opt.equals("+")) {
            System.out.println("Result: " + add(num1, num2));
        } else if (opt.equals("-")) {
            System.out.println("Result: " + min(num1, num2));
        } else if (opt.equals("*")) {
            System.out.println("Result: " + mul(num1, num2));
        } else if (opt.equals("/")) {
            System.out.println("Result: " + div(num1, num2));
        } else {
            System.out.println("Invalid operation!");
        }

        scanner.close();

    }
}
