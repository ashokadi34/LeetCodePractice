package leetCodeProblems;

import java.util.Scanner;

public class SumOfSubarrayRanges {

    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    private long sumMax(int[] nums) {
        int n = nums.length;
        long total = 0;
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || nums[stack[top]] <= nums[i])) {
                int j = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                total += (long) nums[j] * (j - left) * (i - j);
            }
            if (i < n) {
                stack[++top] = i;
            }
        }
        return total;
    }

    private long sumMin(int[] nums) {
        int n = nums.length;
        long total = 0;
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 && (i == n || nums[stack[top]] >= nums[i])) {
                int j = stack[top--];
                int left = top >= 0 ? stack[top] : -1;
                total += (long) nums[j] * (j - left) * (i - j);
            }
            if (i < n) {
                stack[++top] = i;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        int[] nums = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            nums[i] = scanner.nextInt();
        }

        System.out.println(new SumOfSubarrayRanges().subArrayRanges(nums));

        scanner.close();
    }
}