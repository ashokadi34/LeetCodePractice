package leetCodeProblems;

import java.util.Scanner;

public class MinimumBuckets {

    public int minimumBuckets(String hamsters) {
        char[] chars = hamsters.toCharArray();
        int buckets = 0;
        int n = chars.length;

        for (int i = 0; i < n; i++) {
            if (chars[i] != 'H') {
                continue;
            }

            if (i > 0 && chars[i - 1] == 'B') {
                continue;
            }

            if (i + 1 < n && chars[i + 1] == '.') {
                chars[i + 1] = 'B';
                buckets++;
            } else if (i > 0 && chars[i - 1] == '.') {
                chars[i - 1] = 'B';
                buckets++;
            } else {
                return -1;
            }
        }

        return buckets;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter hamsters string (H and .): ");
        String hamsters = scanner.nextLine().trim();

        int result = new MinimumBuckets().minimumBuckets(hamsters);
        System.out.println(result);

        scanner.close();
    }
}