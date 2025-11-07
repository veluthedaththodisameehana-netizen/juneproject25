package operatorpg;

public class operators {
	public static void main(String args[]) {
		int a=30,b=50;
		boolean res=a>b;
		boolean res1=a!=b;
		System.out.println(!res||res1);
		System.out.println(!res&&res1);
		System.out.println(!(res||res1)&&(res||res1));
		System.out.println(!(res && res1) || (res&& res1));
		
	}
}
