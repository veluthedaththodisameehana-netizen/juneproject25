package baiscs;

import java.util.Scanner;

public class printuserstring {
	
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();   // Read user input

        System.out.println("You entered: " + input);

        sc.close();
    }

}
