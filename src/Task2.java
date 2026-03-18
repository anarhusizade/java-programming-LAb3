import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter height: ");
        float heightAnar = scanner.nextFloat();
        System.out.print("Enter weight: ");
        float weightAnar = scanner.nextFloat();

        float bmiAnar = (float) (weightAnar / Math.pow(heightAnar, 2));

        System.out.printf("BMI: %.2f - ", bmiAnar);

        if (bmiAnar < 16.00) {
            System.out.println("starvation");
        } else if (bmiAnar < 17.00) {
            System.out.println("emaciation");
        } else if (bmiAnar < 18.50) {
            System.out.println("underweight");
        } else if (bmiAnar < 23.00) {
            System.out.println("normal, low range");
        } else if (bmiAnar < 25.00) {
            System.out.println("normal, high range");
        } else if (bmiAnar < 27.50) {
            System.out.println("overweight, low range");
        } else if (bmiAnar < 30.00) {
            System.out.println("overweight, high range");
        } else if (bmiAnar < 35.00) {
            System.out.println("1st degree obesity");
        } else if (bmiAnar < 40.00) {
            System.out.println("2nd degree obesity");
        } else {
            System.out.println("3rd degree obesity");
        }
    }
}