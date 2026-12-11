import java.util.Scanner;

public class Exception4 {
    public void exceptionDemo() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");

        try {
            String text = scanner.next();
            int number = Integer.parseInt(text);
            System.out.println(2 / number);
        } catch (NumberFormatException e) {
            System.out.println("Enter a whole number.");
        } catch (ArithmeticException e) {
            System.out.println("Division by zero is not allowed.");
        } catch (Exception e) {
            System.out.println("An error occurred.");
        } finally {
            System.out.println("The program has finished.");
        }
    }

    public static void main(String[] args) {
        Exception4 example = new Exception4();
        example.exceptionDemo();
    }
}
