package oopsconcept;

public class ThreadDemo {

	public static void main(String[] args) throws InterruptedException {
		Thread t=Thread.currentThread();
		System.out.println(t);
		// TODO Auto-generated method stub
		
		//RENAME
		
		String currentThreadName=Thread.currentThread().getName();
		System.out.println("THREAD ");
		
		//PRIORITY
		int currentThreadName1=Thread.currentThread().getPriority();
		System.out.println("cuttentpriority"+currentThreadName);

		//FORLOOP
		
		for(int i=5; i>0; i--) {
			System.out.println(i);
			Thread.sleep(1000);
		}
	}

}
