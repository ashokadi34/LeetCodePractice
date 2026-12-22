package leetCodeProblems;

import java.util.Arrays;
import java.util.Scanner;

public class MinDeletionKDistinct {

    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        Arrays.sort(freq);

        int deletions = 0;
        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        int toRemove = distinct - k;

        for (int i = 0; i < 26 && toRemove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                toRemove--;
            }
        }

        return deletions;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter s: ");
        String s = scanner.nextLine().trim();

        System.out.print("Enter k: ");
        int k = Integer.parseInt(scanner.nextLine().trim());

        System.out.println(new MinDeletionKDistinct().minDeletion(s, k));

        scanner.close();
    }
}