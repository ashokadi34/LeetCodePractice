package leetCodeProblems;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ToggleLightBulbs {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];

        for (int b : bulbs) {
            on[b] = !on[b];
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                result.add(i);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        List<Integer> bulbs = new ArrayList<>();
        System.out.println("Enter " + n + " bulb numbers (1-100):");
        for (int i = 0; i < n; i++) {
            bulbs.add(scanner.nextInt());
        }

        System.out.println(new ToggleLightBulbs().toggleLightBulbs(bulbs));

        scanner.close();
    }
	
	/*
	Example 1 input:
	4
	10 30 20 10
	Expected output: [20, 30]

	Example 2 input:

	2
	100 100
	Expected output: []
	*/
}