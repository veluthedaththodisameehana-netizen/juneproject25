package Threadpro;


class NewThread implements Runnable{
	
public class ImplementRunnable {
}
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		
		// TODO Auto-generated method stub
		
	}

public static void main(String[] args)  {
	for (int i=0; i<5; i++) {
		NewThread ob =NewThread();
		Thread ob1=new Thread(ob);
		ob1.start();
	
		









	

