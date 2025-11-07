package controlstatementwk12;

public class Multiplicationtable {
	public static void main(String[] args) {

        // 1️⃣ Using FOR loop
        System.out.println("Multiplication Table of 24 using FOR loop:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("24 x " + i + " = " + (24 * i));
        }

        System.out.println(); // blank line

        // 2️⃣ Using WHILE loop
        System.out.println("Multiplication Table of 50 using WHILE loop:");
        int j = 1;
        while (j <= 10) {
            System.out.println("50 x " + j + " = " + (50 * j));
            j++;
        }

        System.out.println(); // blank line

        // 3️⃣ Using DO-WHILE loop
        System.out.println("Multiplication Table of 29 using DO-WHILE loop:");
        int k = 1;
        do {
            System.out.println("29 x " + k + " = " + (29 * k));
            k++;
        } while (k <= 10);
    }
}

