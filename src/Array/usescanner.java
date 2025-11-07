package Array;

import java.util.Scanner;

public class usescanner {
	public static void main(String[] args) {
		Scanner scan= new Scanner(System.in);
		int size;
		System.out.println("enter the array size : ");
		int size1= scan.nextInt();

        // Create 1D array
        int[] arr = new int[size1];

        // Input values
        System.out.println("Enter " + size1 + " elements:");
        for (int i = 0; i < size1; i++) {
            System.out.print("arr[" + i + "] = ");
            arr[i] = scan.nextInt();
        }

        // Display array
        System.out.println("\nThe 1D Array is:");
        for (int i = 0; i < size1; i++) {
            System.out.print(arr[i] + " ");
        }

        scan.close();
    }

	}


