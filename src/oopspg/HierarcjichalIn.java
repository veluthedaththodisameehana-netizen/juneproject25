package oopspg;
 class p_vehicles{
	 String company;
	 public void fuel() {
		 System.out.println("petrol");
	 }
 }
 class c_car extends p_vehicles{
	 String color;
	 public void speed() {
		 System.out.println("minimum 120");
	 }
 }
 	class c_bike extends p_vehicles{
 		int price =1000000;
 		public void start() {
 			System.out.println("key start");
 		}
 	}

public class HierarcjichalIn {
	 public static void main(String[] args) {
		 c_car c= new c_car();
		 System.out.println("color="+(c.color));
		 System.out.println("company="+(c.company="i10"));
		 c.fuel();
		 c.speed();
		 
		 c_bike c1=new c_bike();
		 System.out.println("company="+(c1.company="honda"));
		 System.out.println("price="+(c1.price));
		 c.fuel();
		 c1.start();
		         
	 }
}
