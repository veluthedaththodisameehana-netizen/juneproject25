package oopsconcept;

public class BirdsShow implements Parent_BirdsInterface {
	public static void main(String[] args) {
		Parent_BirdsInterface ob=new BirdsShow();
		ob.display();
		ob.sound();
		// TODO Auto-generated method stub

	}

	@Override
	public void sound() {
		// TODO Auto-generated method stub
		System.out.println("kii...ki....kii");
		
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Birds");
		
	}

}
