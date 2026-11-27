package leetCodeProblems;

import java.util.Arrays;

public class MaximumSaleItems {

    static class Solution {
        public int maximumSaleItems(int[][] items, int budget) {
            int n = items.length;

            int maxFactor = 0;
            for (int[] item : items) {
                maxFactor = Math.max(maxFactor, item[0]);
            }

            // Count how many item types have each factor.
            int[] factorCount = new int[maxFactor + 1];
            for (int[] item : items) {
                factorCount[item[0]]++;
            }

            // freeBonus[i] = number of item types j such that
            // items[i][0] divides items[j][0].
            int[] freeBonus = new int[n];
            for (int i = 0; i < n; i++) {
                int factor = items[i][0];
                int count = 0;

                for (int multiple = factor; multiple <= maxFactor; multiple += factor) {
                    count += factorCount[multiple];
                }

                freeBonus[i] = count;
            }

            // dp[b] = maximum total copies obtainable using budget b.
            int[] dp = new int[budget + 1];

            for (int i = 0; i < n; i++) {
                int price = items[i][1];
                int activationValue = freeBonus[i];

                // Buy this item type at least once.
                // It gives 1 purchased copy plus (freeBonus[i] - 1) free copies.
                int[] next = dp.clone();
                for (int b = budget; b >= price; b--) {
                    next[b] = Math.max(next[b], dp[b - price] + activationValue);
                }

                // Buy additional copies of this item type.
                // Each extra copy adds exactly 1 to the answer.
                for (int b = price; b <= budget; b++) {
                    next[b] = Math.max(next[b], next[b - price] + 1);
                }

                dp = next;
            }

            return dp[budget];
        }
    }

	//test cases
    public static void main(String[] args) {
        Solution solution = new Solution();

        int[][] items1 = {
            {6, 2},
            {2, 6},
            {3, 4}
        };
        int budget1 = 9;
        System.out.println(solution.maximumSaleItems(items1, budget1)); // Expected: 4

        int[][] items2 = {
            {2, 4},
            {3, 2},
            {4, 1},
            {6, 4},
            {12, 4}
        };
        int budget2 = 8;
        System.out.println(solution.maximumSaleItems(items2, budget2)); // Expected: 10
    }
}