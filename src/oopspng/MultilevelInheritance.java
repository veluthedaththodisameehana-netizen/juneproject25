package oopspng;

class Animals1{
	String color;
	public void eat () {
		System.out.println("eating..........");
	}
}
	class dogs1 extends Animals1{
		String breed ="lab";
		public void sound() {
			System.out.println("bark.......");
			
		}
	}
		 class puppies extends Animals1{
			int age =1;
			public String breed;
			public void hobby () {
				System.out.println("playing.....");
				
			}
			public void sound() {
				// TODO Auto-generated method stub
				
			}
			
		}
public class MultilevelInheritance {
	public static void main(String[] args) {
		puppies dog=new puppies();
		System.out.println("breed= "+(dog.breed="lab"));
		System.out.println("color= "+(dog.color="grey"));
		System.out.println("age= "+(dog.age));
		
		dog.hobby();
		dog.sound();
		dog.eat();
		
	}

}
