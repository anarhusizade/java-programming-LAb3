import java.util.Random;

public class Task5 {
    public static void main(String[] args) {
        Random rand = new Random();
        int countAnar = 0;
        int minAnar = 101;
        int maxAnar = 0;

        System.out.print("Drawn numbers: ");

        while (countAnar < 10) {
            int current = rand.nextInt(100) + 1;
            System.out.print(current + " ");

            if (current > maxAnar) maxAnar = current;
            if (current < minAnar) minAnar = current;

            countAnar++;
        }

        System.out.println("\nLargest: " + maxAnar);
        System.out.println("Smallest: " + minAnar);
    }
}
