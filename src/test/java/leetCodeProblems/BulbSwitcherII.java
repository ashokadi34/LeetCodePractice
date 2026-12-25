package leetCodeProblems;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class BulbSwitcherII {

    public int flipLights(int n, int presses) {
        int m = Math.min(n, 3);
        Set<Integer> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int size = Integer.bitCount(mask);
            if (size > presses || (presses - size) % 2 != 0) {
                continue;
            }

            int state = 0;
            for (int i = 0; i < m; i++) {
                int label = i + 1;
                int flips = 0;

                if ((mask & 1) != 0) flips++;
                if ((mask & 2) != 0 && label % 2 == 0) flips++;
                if ((mask & 4) != 0 && label % 2 == 1) flips++;
                if ((mask & 8) != 0 && (label - 1) % 3 == 0) flips++;

                if (flips % 2 == 1) {
                    state |= (1 << i);
                }
            }
            states.add(state);
        }

        return states.size();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        System.out.print("Enter presses: ");
        int presses = scanner.nextInt();

        System.out.println(new BulbSwitcherII().flipLights(n, presses));

        scanner.close();
    }
	
	/*
	Sample input - output:
	| n | presses | Output |
	| - | ------- | ------ |
	| 1 | 1       | 2      |
	| 2 | 1       | 3      |
	| 3 | 1       | 4      |
	*/
}
