package leetCodeProblems;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class KthDistinctString {

    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();

        for (String s : arr) {
            freq.merge(s, 1, Integer::sum);
        }

        for (String s : arr) {
            if (freq.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = Integer.parseInt(scanner.nextLine().trim());

        String[] arr = new String[n];
        System.out.println("Enter " + n + " strings (one per line):");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextLine().trim();
        }

        System.out.print("Enter k: ");
        int k = Integer.parseInt(scanner.nextLine().trim());

        System.out.println("\"" + new KthDistinctString().kthDistinct(arr, k) + "\"");

        scanner.close();
    }
	
	/*
	Example 1 input:
	
	6
	d
	b
	c
	b
	c
	a
	2
	Expected output: "a"
	---
	Example 2 input:
	
	3
	a
	b
	a
	3
	Expected output: ""
	*/
	
}