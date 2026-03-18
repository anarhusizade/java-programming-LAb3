public class Task4 {
    public static void main(String[] args) {
        int sumAnar = 0;

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                sumAnar += i;
            }
        }

        System.out.println("Sum of even numbers (1-100): " + sumAnar);
    }
}