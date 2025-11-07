package oopsconcept;

abstract class PVehicles{
	abstract public void starts();
	public void speed() {
		System.out.println("130");
	}
}
 class Bikes extends PVehicles{

	@Override
	public void starts() {
		// TODO Auto-generated method stub
		System.out.println("kick start");
		
	}
	
	
}
 class cars extends PVehicles{
	 @Override
	 public void starts() {
	 	// TODO Auto-generated method stub
		 System.out.println("self start");
	 	
	 }
 }
public class AbstractPrgrm {

	public static void main(String[] args) {
		Bikes b=new Bikes();
		cars cars=new cars();
		cars.starts();
		b.starts();
		b.speed();
		// TODO Auto-generated method stub

	}}






