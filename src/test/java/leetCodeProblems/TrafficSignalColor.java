package leetCodeProblems;

import java.util.Scanner;

public class TrafficSignalColor {

    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        }
        if (timer == 30) {
            return "Orange";
        }
        if (timer > 30 && timer <= 90) {
            return "Red";
        }
        return "Invalid";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter timer: ");
        int timer = scanner.nextInt();

        System.out.println(new TrafficSignalColor().trafficSignal(timer));

        scanner.close();
    }
	
	/*
	Test cases input:
	| timer | Output  |
	| ----- | ------- |
	| 60    | Red     |
	| 5     | Invalid |
	| 0     | Green   |
	| 30    | Orange  |
	| 91    | Invalid |
	*/
}