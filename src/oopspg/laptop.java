package oopspg;

class laptop{
	String color;
	String brand;
	 public void performance() {
	        System.out.println("Laptop is performing...");
	    }
	}

	class GamingLaptop extends laptop {  // Child class
	    String type = "Gaming Laptop";
	public String color;
	public String brand;

	    public void feature() {
	        System.out.println("Special Feature: High Performance Gaming");
	    }
	}
	

	public class laptop {
	    public static void main(String[] args) {
	        GamingLaptop gl = new GamingLaptop();
	        gl.color = "Black";
	        gl.brand = "Dell";

	        System.out.println("Type: " + gl.type);
			System.out.println("Brand: " + gl.brand);
	        System.out.println("Color: " + gl.color);

	        
	    }
	}
