package Threadpro;

public class ExtendsThread {
	class THREAD extends Thread{
		public void run() {
			for (int i=1; i<5; i++) {
				System.out.println("THREAD");
			}
			
		}
	}
	public static void main(String[] args) {
		
		Thread ob= new Thread();
		ob.start();
		for (int i=1; i<5; i++) {
			System.out.println("THREAD");
		}
		// TODO Auto-generated method stub

	}

}
