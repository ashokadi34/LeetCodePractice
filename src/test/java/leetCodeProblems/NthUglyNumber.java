package leetCodeProblems;

public class NthUglyNumber {

    static class Solution {
        public int nthUglyNumber(int n, int a, int b, int c) {
            long low = 1;
            long high = 2_000_000_000L;

            long lcmAB = lcm(a, b);
            long lcmAC = lcm(a, c);
            long lcmBC = lcm(b, c);
            long lcmABC = lcm(lcmAB, c);

            while (low < high) {
                long mid = low + (high - low) / 2;

                long count = countUglyNumbers(
                        mid, a, b, c, lcmAB, lcmAC, lcmBC, lcmABC
                );

                if (count < n) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }

            return (int) low;
        }

        private long countUglyNumbers(
                long x,
                long a,
                long b,
                long c,
                long lcmAB,
                long lcmAC,
                long lcmBC,
                long lcmABC
        ) {
            return x / a
                    + x / b
                    + x / c
                    - x / lcmAB
                    - x / lcmAC
                    - x / lcmBC
                    + x / lcmABC;
        }

        private long gcd(long x, long y) {
            while (y != 0) {
                long remainder = x % y;
                x = y;
                y = remainder;
            }
            return x;
        }

        private long lcm(long x, long y) {
            return x / gcd(x, y) * y;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        System.out.println(solution.nthUglyNumber(3, 2, 3, 5)); // 4
        System.out.println(solution.nthUglyNumber(4, 2, 3, 4)); // 6
        System.out.println(solution.nthUglyNumber(5, 2, 11, 13)); // 10
    }
}