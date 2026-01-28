import java.util.Scanner;
import java.util.InputMismatchException;

public class DivisionDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = 0, b = 0;

        try {
            System.out.print("Enter first integer: ");
            a = scanner.nextInt();

            System.out.print("Enter second integer: ");
            b = scanner.nextInt();

            int result = a / b;
            System.out.println("Division result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. Please enter integers only.");
        } finally {
            System.out.println("Program Execution Completed");
            scanner.close();
        }
    }
}
