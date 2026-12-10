package leetCodeProblems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ReplaceElements {

    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexOf = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            indexOf.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = indexOf.remove(oldVal);
            nums[idx] = newVal;
            indexOf.put(newVal, idx);
        }

        return nums;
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

        System.out.print("Enter m: ");
        int m = scanner.nextInt();

        int[][] operations = new int[m][2];
        System.out.println("Enter each operation as: old new");
        for (int i = 0; i < m; i++) {
            operations[i][0] = scanner.nextInt();
            operations[i][1] = scanner.nextInt();
        }

        int[] result = new ReplaceElements().arrayChange(nums, operations);
        System.out.println(Arrays.toString(result));

        scanner.close();
    }
	
	/*
	Example input:
	4
	1 2 4 6
	3
	1 3
	4 7
	6 1
	Expected output:
	[3, 2, 7, 1]
	*/
}