import java.util.Scanner;

public class SafeCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("Enter first number (or 'exit'): ");
            String  num1 = input.nextLine();
            if (num1.equalsIgnoreCase("exit"))
                break;

            System.out.print("Enter second number: ");
            String num2 = input.nextLine();
            if (num2.equalsIgnoreCase("exit"))
                break;

            try {
                  int n1 = Integer.parseInt(num1);
                  int n2 = Integer.parseInt(num2);
                    System.out.println("Result: " + (n1 / n2));

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter valid integers only.");
            } catch (ArithmeticException e) {
                System.out.println("Error: Cannot divide by zero. Try again.");
            }
        }
        System.out.println("Goodbye!");
    }


}