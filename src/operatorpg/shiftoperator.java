package operatorpg;

public class shiftoperator {
	public static void main(String args[]) {
		int x=5 , y=-5;
		System.out.println(x>>2);
		System.out.println(x<<2);
		System.out.println(x>>>2);
		
		System.out.println(y>>2);
		System.out.println(y<<2);
		System.out.println(y>>>2);
		
		//converted to integer -- binary 
		
		System.out.println(Integer.toBinaryString(y));
		System.out.println(Integer.toBinaryString(x));
		
		
	}

}
