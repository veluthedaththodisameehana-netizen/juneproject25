package baiscs;

public class Avaregearray {

	public static void main(String[] args) {
		
		
		 int[] numbers = {10, 20, 30, 40, 50};
	        int sum = 0;
	        
	        // Calculate sum of array elements
	        for (int i = 0; i < numbers.length; i++) {
	            sum += numbers[i];
	        }

	        // Calculate average
	        double average = (double) sum / numbers.length;

	        // Display result
	        System.out.println("Average value of array elements: " + average);
	    }
	
		
		// TODO Auto-generated method stub

	}


