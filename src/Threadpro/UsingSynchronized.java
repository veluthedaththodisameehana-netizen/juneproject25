package Threadpro;

class Maths{
	public synchronized void multable(int num) {
		for (int i=1; i<=10; i++) {
			System.out.println(num+"*"+"="+(num*i));
		}
}
	class Thread1 extends Thread{
		Maths obj;
		public Thread1 (Maths obj) {
			this.obj=obj;
		}
		public void run() {
			obj.multable(2);
			try {
				Thread.sleep(1000);
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			}
			}
	class Thread2 extends Thread{
		Maths obj;
		public Thread2 (Maths obj) {
			this.obj=obj;
		}
	
		public void run() {
			class Thread3 extends Thread{
				Maths obj;
				public Thread3 (Maths obj) {
					this.obj=obj;
			
		}
		
			