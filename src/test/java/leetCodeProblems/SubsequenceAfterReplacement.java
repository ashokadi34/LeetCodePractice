package leetCodeProblems;

import java.util.Arrays;
import java.util.Scanner;

public class SubsequenceAfterReplacement {

    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        int INF = Integer.MAX_VALUE;
        int[] pre = new int[m + 1];
        int[] suf = new int[m + 1];

        Arrays.fill(pre, INF);
        Arrays.fill(suf, -1);

        pre[0] = 0;
        int j = 0;
        for (int i = 0; i < m; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == n) {
                break;
            }
            pre[i + 1] = j + 1;
            j++;
        }

        suf[m] = n;
        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                break;
            }
            suf[i] = j;
            j--;
        }

        for (int k = 0; k < m; k++) {
            if (pre[k] != INF && suf[k + 1] != -1 && pre[k] < suf[k + 1]) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter s: ");
        String s = scanner.nextLine().trim();

        System.out.print("Enter t: ");
        String t = scanner.nextLine().trim();

        System.out.println(new SubsequenceAfterReplacement().canMakeSubsequence(s, t));

        scanner.close();
    }
}