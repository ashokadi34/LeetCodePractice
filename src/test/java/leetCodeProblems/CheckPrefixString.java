package leetCodeProblems;

import java.util.Scanner;

public class CheckPrefixString {

    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.append(word);

            if (sb.length() > s.length()) {
                return false;
            }

            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter s: ");
        String s = scanner.nextLine().trim();

        System.out.print("Enter number of words: ");
        int n = Integer.parseInt(scanner.nextLine().trim());

        String[] words = new String[n];
        System.out.println("Enter " + n + " words (one per line):");
        for (int i = 0; i < n; i++) {
            words[i] = scanner.nextLine().trim();
        }

        System.out.println(new CheckPrefixString().isPrefixString(s, words));

        scanner.close();
    }
}