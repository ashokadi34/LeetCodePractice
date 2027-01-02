package leetCodeProblems;

import java.util.Scanner;

public class SecondLargestDigit {

    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c < '0' || c > '9') {
                continue;
            }

            int digit = c - '0';

            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit < largest && digit > secondLargest) {
                secondLargest = digit;
            }
        }

        return secondLargest;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter s: ");
        String s = scanner.nextLine().trim();

        int result = new SecondLargestDigit().secondHighest(s);
        System.out.println(result);

        scanner.close();
    }
	
	/*
	Example input:
	dfa12321afd
	Result:
	2
	*/
}