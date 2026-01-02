package Basic;

import java.util.Random;
import java.util.Scanner;

public class FlipCoin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter number of times to flip coin: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
            return;
        }

        int heads = 0;
        int tails = 0;

        for (int i = 0; i < n; i++) {
            if (random.nextDouble() < 0.5) {
                tails++;
            } else {
                heads++;
            }
        }

        double headPercent = (heads * 100.0) / n;
        double tailPercent = (tails * 100.0) / n;

        System.out.println("Heads Percentage: " + headPercent + "%");
        System.out.println("Tails Percentage: " + tailPercent + "%");
    }
}
