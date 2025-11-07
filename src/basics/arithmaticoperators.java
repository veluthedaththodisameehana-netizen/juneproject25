package basics;

public class arithmaticoperators{ 
	public static void main(String args[]) {
		int a=20,b=30,c=40,x=20,z=10,y=20,mod,num=10,div;
		float divoper,muloper,diffoper;
		mod=a%b;
		div=num/c;
		divoper=4/2+8*4-(5+2)%3;
		muloper=x+z/x+(z%y)*(2-x);
		diffoper=z/x+y*x-(y+x)%z;
		System.out.println("mod="+mod+"\n");
		System.out.println("div="+div+"\n");
		System.out.println("divoper="+divoper+"\n");
		System.out.println("muloper="+muloper+"\n");
		System.out.println("diffoper="+diffoper+"\n");
		
	}

}
