package basics;

public class typecasting {
	public static void main(String args[]) {
		char val='A';
		int num =val;
		float dec=num;
		
		System.out.println(val+"\n"+num+"\n"+dec);
		
		//narrowing type casting 
		
		float value=95.0f;
		int numb=(int) value;
		char exp=(char)numb;
		System.out.println(value+"\n"+numb+"\n"+exp);
	}

}
