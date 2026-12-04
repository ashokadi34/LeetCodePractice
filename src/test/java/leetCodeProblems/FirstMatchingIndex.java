package leetCodeProblems;

import java.util.Scanner;

public class FirstMatchingIndex {

    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = scanner.nextLine();

        FirstMatchingIndex solution = new FirstMatchingIndex();
        int result = solution.firstMatchingIndex(s);

        System.out.println(result);

        scanner.close();
    }
}