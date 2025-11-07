package oopspg;
	
	class Animals{
		String color;
		public void eat() {
			System.out.println("Animals eating...");
			
		}
	}
		class dog extends Animals{
			String breed ="lab";
			
			public void sound() {
				System.out.println("Barking..");
				
			}
		}
	
public class singleinheritance {
	
	public static void main(String[] args) {	
		dog ob=new dog ();
		System.out.println("breed:"+(ob.breed));
		System.out.println("color:"+(ob.color="brown"));
		ob.sound();
	}

}
