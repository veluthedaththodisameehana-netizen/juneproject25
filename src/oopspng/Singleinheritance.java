package oopspng;
class Laptop {
    String color;
    String brand;

    public void performance() {
        System.out.println("Laptop is performing well...");
    }
}

class GamingLaptop extends Laptop {   // Child class
    String graphicsCard = "NVIDIA RTX 4060";

    public void specialFeature() {
        System.out.println("High-end Gaming Enabled!");
    }
}

public class Singleinheritance {
	 public static void main(String[] args) {
	        GamingLaptop gl = new GamingLaptop();

	        // Assign parent class properties
	        gl.color = "Black";
	        gl.brand = "Dell";

	        // Print details
	        System.out.println("Brand: " + gl.brand);
	        System.out.println("Color: " + gl.color);
	        

	        // Call methods
	        gl.performance();     // Parent class method
	        gl.specialFeature();  // Child class method
	    }
	}


