package leetCodeProblems;

import java.util.Scanner;

public class FindCenterStarGraph {

    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];

        if (a == edges[1][0] || a == edges[1][1]) {
            return a;
        }

        return b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of edges (n - 1): ");
        int m = scanner.nextInt();

        int[][] edges = new int[m][2];
        System.out.println("Enter each edge as: u v");
        for (int i = 0; i < m; i++) {
            edges[i][0] = scanner.nextInt();
            edges[i][1] = scanner.nextInt();
        }

        System.out.println(new FindCenterStarGraph().findCenter(edges));

        scanner.close();
    }
}