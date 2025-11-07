package Basicswrk12;

public class ExpressionValue {
	 public static void main(String[] args) {

		 // a) (101 + 0) / 3
	        double a = (101 + 0) / 3.0;   // use 3.0 to get decimal result

	        // b) 3.0e-6 * 10000000.1
	        double b = 3.0e-6 * 10000000.1;

	        // c) true && true
	        boolean c = true && true;

	        // d) false && true
	        boolean d = false && true;

	        // e) (false && false) || (true && true)
	        boolean e = (false && false) || (true && true);

	        // f) (false || false) && (true && true)
	        boolean f = (false || false) && (true && true);

	        // Print the results
	        System.out.println("a) (101 + 0) / 3 = " + a);
	        System.out.println("b) 3.0e-6 * 10000000.1 = " + b);
	        System.out.println("c) true && true = " + c);
	        System.out.println("d) false && true = " + d);
	        System.out.println("e) (false && false) || (true && true) = " + e);
	        System.out.println("f) (false || false) && (true && true) = " + f);
	    }

}
