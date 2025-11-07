package controllstatementsw1;

import java.util.Scanner;

public class CompareTwo {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input first integer: ");
        int first = sc.nextInt();

        System.out.print("Input second integer: ");
        int second = sc.nextInt();

        // Comparisons
        if (first != second) {
            System.out.println(first + " != " + second);
        }

        if (first < second) {
            System.out.println(first + " < " + second);
        }

        if (first <= second) {
            System.out.println(first + " <= " + second);
        }

        sc.close();
    }
}

