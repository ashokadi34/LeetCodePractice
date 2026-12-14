package leetCodeProblems;

import java.util.Scanner;

public class TeemoAttacking {

    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int total = 0;

        for (int i = 0; i < timeSeries.length - 1; i++) {
            total += Math.min(duration, timeSeries[i + 1] - timeSeries[i]);
        }

        return total + duration;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        int[] timeSeries = new int[n];
        System.out.println("Enter " + n + " attack times (non-decreasing):");
        for (int i = 0; i < n; i++) {
            timeSeries[i] = scanner.nextInt();
        }

        System.out.print("Enter duration: ");
        int duration = scanner.nextInt();

        System.out.println(new TeemoAttacking().findPoisonedDuration(timeSeries, duration));

        scanner.close();
    }
}