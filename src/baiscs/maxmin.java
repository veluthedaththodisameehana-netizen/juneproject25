package baiscs;

import java.util.Scanner;

public class maxmin {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        // Input array size
	        System.out.print("Enter the size of the array: ");
	        int size = sc.nextInt();

	        int[] arr = new int[size];

	        // Input array elements
	        System.out.println("Enter the elements of the array:");
	        for (int i = 0; i < size; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Initialize max and min with first element
	        int max = arr[0];
	        int min = arr[0];

	        // Find max and min
	        for (int i = 1; i < size; i++) {
	            if (arr[i] > max) {
	                max = arr[i];
	            }
	            if (arr[i] < min) {
	                min = arr[i];
	            }
	        }

	        // Display results
	        System.out.println("Maximum value = " + max);
	        System.out.println("Minimum value = " + min);

	        sc.close();
	    }
	}