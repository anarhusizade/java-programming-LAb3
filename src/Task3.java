import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a: ");
        double aAnar = scanner.nextDouble();
        System.out.print("Enter b: ");
        double bAnar = scanner.nextDouble();
        System.out.print("Enter c: ");
        double cAnar = scanner.nextDouble();

        double deltaAnar = Math.pow(bAnar, 2) - (4 * aAnar * cAnar);

        int rootsCount;
        if (deltaAnar > 0) rootsCount = 2;
        else if (deltaAnar == 0) rootsCount = 1;
        else rootsCount = 0;

        switch (rootsCount) {
            case 2:
                double x1 = (-bAnar + Math.sqrt(deltaAnar)) / (2 * aAnar);
                double x2 = (-bAnar - Math.sqrt(deltaAnar)) / (2 * aAnar);
                System.out.printf("Two roots: x1 = %.2f, x2 = %.2f%n", x1, x2);
                break;
            case 1:
                double x = -bAnar / (2 * aAnar);
                System.out.printf("One root: x = %.2f%n", x);
                break;
            case 0:
                System.out.println("No real roots.");
                break;
        }
    }
}
