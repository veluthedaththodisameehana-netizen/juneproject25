package basicswrk;

public class Swapping {
	public static void main(String[] args) {
        int a = 50;
        int b = 20;

        System.out.println("Before swapping: a = " + a + ", b = " + b);

        int swap = a; 
        a = b;
        b = swap;

        System.out.println("After swapping: a = " + a + ", b = " + b);
    }

}
