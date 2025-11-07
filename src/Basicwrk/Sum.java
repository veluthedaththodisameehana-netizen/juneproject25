package Basicwrk;

import java.util.Scanner;

public class Sum {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input three integers
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        // Check if sum of a and b equals c
        boolean isEqual = (a + b == c);

        // Display result
        System.out.println("The sum of " + a + " and " + b + " is " + (a + b));
        System.out.println("Is the sum equal to " + c + "? → " + isEqual);

        sc.close();
    }

}
