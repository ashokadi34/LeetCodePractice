package leetCodeProblems;

public class MaxLength {

    public static int maxLength(int[] nums) {
        int n = nums.length;
        int answer = 0;

        // Maximum possible LCM for values 1..10 is 2520.
        // Maximum element is 10, so any useful product is at most 25200.
        int maxUsefulProduct = 2520 * 10;

        for (int start = 0; start < n; start++) {
            long product = 1;
            int gcd = 0;
            int lcm = 1;

            for (int end = start; end < n; end++) {
                product *= nums[end];
                gcd = gcd(gcd, nums[end]);
                lcm = lcm(lcm, nums[end]);

                if (product == (long) gcd * lcm) {
                    answer = Math.max(answer, end - start + 1);
                }

                if (product > maxUsefulProduct) {
                    break;
                }
            }
        }

        return answer;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    private static int lcm(int a, int b) {
        return a / gcd(a, b) * b;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 1, 2, 1, 1, 1};
        System.out.println(maxLength(nums1)); // Output: 5

        int[] nums2 = {2, 3, 4, 5, 6};
        System.out.println(maxLength(nums2)); // Output: 3

        int[] nums3 = {1, 2, 3, 1, 4, 5, 1};
        System.out.println(maxLength(nums3)); // Output: 5
    }
}