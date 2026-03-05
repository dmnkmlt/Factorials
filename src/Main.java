import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        boolean exceptionOccured = false;

        try {
            int numberInput = getIntInputFromUser();

            // now I have a number
            int myFactorial = getFactorialOf(numberInput);

            System.out.println(myFactorial);

        } catch (Exception e) {
            System.out.println(e.getMessage());
            exceptionOccured = true;
        } finally {
            if (exceptionOccured) {
                System.out.println("No factorial for you!");
            } else {
                System.out.println("We are done!");
            }
        }

    }

    public static int getFactorialOf(int num) throws IllegalArgumentException {

        int factorial;

        if (num < 1) {
            throw new IllegalArgumentException("Factorial input must be 1 or greater");
        }

        if (num == 1) {
            factorial = 1;
        } else {
            factorial = num * getFactorialOf(num - 1);

            if (factorial < 1) {
                throw new IllegalArgumentException("Integer overflow!");
            }
        }

        return factorial;

    }

    public static int getIntInputFromUser() throws InputMismatchException {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Which number do you want to calculate the factorial of? ");

            return scanner.nextInt();

        } catch (InputMismatchException e) {
            throw new InputMismatchException("Invalid input, expecting int!");
        }
    }
}