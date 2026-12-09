package leetCodeProblems;

import java.util.Scanner;

public class MatchReplacement {

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canMap = new boolean[128][128];

        for (char[] m : mappings) {
            canMap[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i + m <= n; i++) {
            boolean ok = true;

            for (int j = 0; j < m; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && !canMap[a][b]) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter s: ");
        String s = scanner.nextLine().trim();

        System.out.print("Enter sub: ");
        String sub = scanner.nextLine().trim();

        System.out.print("Enter number of mappings: ");
        int k = Integer.parseInt(scanner.nextLine().trim());

        char[][] mappings = new char[k][2];

        if (k > 0) {
            System.out.println("Enter each mapping as: old new");
        }
        for (int i = 0; i < k; i++) {
            String[] parts = scanner.nextLine().trim().split("\\s+");
            mappings[i][0] = parts[0].charAt(0);
            mappings[i][1] = parts[1].charAt(0);
        }

        boolean result = new MatchReplacement().matchReplacement(s, sub, mappings);
        System.out.println(result);

        scanner.close();
    }
}

