package controlstatementwk12;

public class ArmstrongNumber {
	public static void main(String[] args) {
        System.out.println("Armstrong numbers between 1 and 500 are:");

        for (int num = 1; num <= 500; num++) {
            int originalNum = num;
            int sum = 0;

            // Find sum of cubes of digits
            while (originalNum != 0) {
                int digit = originalNum % 10;
                sum += digit * digit * digit;
                originalNum /= 10;
            }

            // Check Armstrong condition
            if (sum == num) {
                System.out.println(num);
            }
        }
    }
}
	