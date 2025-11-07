package oopspng;
class Vehicle {
    String brand;
    String color;
    public void start() {
        System.out.println("Vehicle is starting...");
    }
}
	class Car extends Vehicle {
    int wheels = 4;
    public void drive() {
        System.out.println("Car is driving...");
    }
}

	class MarutiCar extends Car {
	    int fuelCapacity = 40;  // in liters
	    public void refuel() {
	        System.out.println("Maruti Car is refueling with petrol...");
		        
	}}
	
	    
public class MultilevelInheri {
	 public static void main(String[] args) {
	        MarutiCar maruti = new MarutiCar();
	        System.out.println("Brand = " + maruti.brand+"maruti");
	        System.out.println("Wheels = " + maruti.wheels);
	        System.out.println("Fuel Capacity = " + maruti.fuelCapacity + " liters");
	        System.out.println("color = " + maruti.color + " black");
	        
	        maruti.start();    // from Vehicle
	        maruti.drive();    // from Car
	        maruti.refuel(); 
	        

}

}