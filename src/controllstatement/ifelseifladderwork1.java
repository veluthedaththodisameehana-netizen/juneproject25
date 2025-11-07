package controllstatement;

public class ifelseifladderwork1 {
	public static void main(String args[]) {
		int mark=90;
		if(mark>=90) {
			System.out.println("the grade is A");
		}
		else if(mark>=70 || mark<=89){
			System.out.println("the grade is B");
		}
		else if(mark>=50 || mark<=69) {
			System.out.println("the grade is c");
		}
		else if(mark<50) {
			System.out.println("the grade is d");
		}
	}

}
