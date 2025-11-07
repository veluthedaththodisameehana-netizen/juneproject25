package Basicwrk;

public class compare {
	public static void main(String[] args) {
        int f_n = 25;
        int s_n = 39;

        System.out.println("f_n : " + f_n);
        System.out.println("s_n : " + s_n);
        System.out.println("\nCheck the following expressions:");

        
        // 1. 25 != 39
        System.out.println("1. " + f_n + " != " + s_n + " → " + (f_n != s_n));

        // 2. 25 < 39
        System.out.println("2. " + f_n + " < " + s_n + " → " + (f_n < s_n));

        // 3. 25 <= 39
        System.out.println("3. " + f_n + " <= " + s_n + " → " + (f_n <= s_n));
    }

}
