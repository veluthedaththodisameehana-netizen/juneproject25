package Basicwrk;

import java.util.Scanner;

public class EvenorNot {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Accept a number
	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        // Check even or odd using ternary operator
	        String result = (num % 2 == 0) ? "Even number" : "Odd number";

	        // Display result
	        System.out.println(num + " is an " + result);

	        sc.close();
	    }

}
