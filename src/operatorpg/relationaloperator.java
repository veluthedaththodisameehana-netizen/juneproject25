package operatorpg;

public class relationaloperator {
	public static void main(String args[]) {
		//greater than equal to:
		int x=2,y=3,z=4;
		boolean r1=x>y;
		boolean r2=y>=z;
		System.out.println(r1+"\n"+r2);
		
		//smaller than equal to:
		boolean r3=x<y;
		boolean r4=y<=z;
		System.out.println(r3+"\n"+r4);
		
		//equal to ,not equal to :
		boolean r5=x==y;
		boolean r6=y!=z;
		System.out.println(r5+"\n+"+r6);
		
		//assignment operators
		int num1=100,num2=150;
		num1+=num2;  
		System.out.println(num1);
		
	}

}
