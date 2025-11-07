package loopstatement;
import java.util.Scanner;

public class fibanocciwrk {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

        // Input from user
        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();

        int a = 0, b = 1;

        System.out.print("Fibonacci Series: ");

        for (int i = 0; i < n; i++) {
            System.out.print(a);  // no space, prints in one line continuously
            int c = a + b;
            a = b;
            b = c;
        }

        sc.close();
	}

}
