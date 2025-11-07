package oopspg;

public class singleinheritanceWrk1 {
	class lap{
		  String color;
		    String brand;

		    public void performance() {
		        System.out.println("Laptop is performing...");
		    }
		}

		class GamingLaptop extends Laptop {  // Child class
		    String type = "Gaming Laptop";

		    public void feature() {
		        System.out.println("Special Feature: High Performance Gaming");
		    }
		}

		public class SingleInheritance {
		    public static void main(String[] args) {
		        GamingLaptop gl = new GamingLaptop();
		        gl.color = "Black";
		        gl.brand = "Dell";

		        System.out.println("Type: " + gl.type);
		        System.out.println("Brand: " + gl.brand);
		        System.out.println("Color: " + gl.color);

		        gl.feature();       // Child class method
		        gl.performance();   // Parent class method
		    }
		}
	}

}
