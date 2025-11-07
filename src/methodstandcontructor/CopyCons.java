package methodstandcontructor;

public class CopyCons {
	float areaOfRect;
	public CopyCons(int l,int b) {
		areaOfRect=l*b;
	}
	public void display() {
		System.out.println("Ares="+areaOfRect);
	}
	
	public static void main(String[] args) {
		CopyCons ob=new CopyCons(2,6);
		ob display();
		// TODO Auto-generated method stub

	}

}
