package controlstatementwk12;

public class Arraygreaterthan {
	 public static void main(String[] args) {
	        // Given array
	        int[] arr = {1, 4, 17, 7, 25, 3, 100};

	        int sum = 0;
	        int n = arr.length;

	        // Calculate sum of elements
	        for (int num : arr) {
	            sum += num;
	        }

	        // Calculate average
	        double average = (double) sum / n;
	        System.out.println("The average of the said array is: " + average);

	        // Find numbers greater than average
	        System.out.println("The numbers in the said array that are greater than the average are:");
	        for (int num : arr) {
	            if (num > average) {
	                System.out.println(num);
	            }
	        }
	    }
	}


