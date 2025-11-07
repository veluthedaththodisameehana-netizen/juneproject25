package controllstatementsw1;

import java.util.Scanner;

public class Equality {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        System.out.print("Enter fourth number: ");
        int d = sc.nextInt();

        if (a == b && b == c && c == d) {
            System.out.println("All numbers are equal");
        } else {
            System.out.println("Numbers are not equal");
        }

        sc.close();
    }
}

