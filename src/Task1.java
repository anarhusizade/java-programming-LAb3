import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        float firstNumberAnar = scanner.nextFloat();
        System.out.print("Enter second number: ");
        float secondNumberAnar = scanner.nextFloat();
        System.out.printf("Sum: %.2f%n", (firstNumberAnar + secondNumberAnar));
        System.out.printf("Difference: %.2f%n", (firstNumberAnar - secondNumberAnar));
        System.out.printf("Product: %.2f%n", (firstNumberAnar * secondNumberAnar));

        if (secondNumberAnar != 0) {
            System.out.printf("Quotient: %.2f%n", (firstNumberAnar / secondNumberAnar));
        } else {
            System.out.println("Quotient: Division by zero error.");
        }
    }
}