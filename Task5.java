import java.util.Scanner;

public class Task5 {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char choice;

        do {
            try {
                System.out.print("Enter First Number: ");
                double num1 = sc.nextDouble();

                System.out.print("Enter Operator (+,-,*,/): ");
                char op = sc.next().charAt(0);

                System.out.print("Enter Second Number: ");
                double num2 = sc.nextDouble();

                switch (op) {
                    case '+':
                        System.out.println("Result = " + add(num1, num2));
                        break;

                    case '-':
                        System.out.println("Result = " + subtract(num1, num2));
                        break;

                    case '*':
                        System.out.println("Result = " + multiply(num1, num2));
                        break;

                    case '/':
                        System.out.println("Result = " + divide(num1, num2));
                        break;

                    default:
                        System.out.println("Invalid Operator");
                }

            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }

            System.out.print("Do another calculation? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        sc.close();
    }
}
