package leetCodeProblems;


import java.util.Arrays;
import java.util.Comparator;

public class MaximumSaleItems2 {

    public static int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Step 1: Count frequency of factors
        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Step 2: Calculate divisibility counts
        int[] divisible = new int[n + 1];

        for (int f = 1; f <= n; f++) {
            for (int j = f; j <= n; j += f) {
                divisible[f] += freq[j];
            }
        }

        // Step 3: Find minimum price
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 4: Sort items by price
        Arrays.sort(items, Comparator.comparingInt(a -> a[1]));

        long remainingBudget = budget;
        long purchasedBundles = 0;

        // Step 5: Greedy purchasing
        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            if (price > 2L * minPrice) {
                break;
            }

            long available = divisible[factor] - 1;
            long affordable = remainingBudget / price;

            long buy = Math.min(available, affordable);

            purchasedBundles += buy;
            remainingBudget -= buy * price;
        }

        // Step 6: Buy additional cheapest items
        long additionalItems = remainingBudget / minPrice;

        return (int) (2 * purchasedBundles + additionalItems);
    }

    public static void main(String[] args) {

        // Example 1
        int[][] items1 = {
            {1, 6},
            {2, 4},
            {3, 5}
        };

        int budget1 = 19;

        System.out.println("Example 1 Output: "
                + maximumSaleItems(items1, budget1));

        // Example 2
        int[][] items2 = {
            {2, 8},
            {1, 10},
            {6, 6},
            {4, 12},
            {5, 20},
            {5, 17}
        };

        int budget2 = 35;

        System.out.println("Example 2 Output: "
                + maximumSaleItems(items2, budget2));
    }
}

