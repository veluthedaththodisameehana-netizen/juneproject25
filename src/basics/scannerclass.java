package basics;

import java.util.Scanner;

public class scannerclass {
	public static void main(String args[]) {
		String Name;
		int Id;
		Float Totalmark;
		Scanner scan=new Scanner(System.in);
		System.out.println("enter your name");
		Name=scan.next();
		System.out.println("enter your Id");
		Id=scan.nextInt();
		System.out.println("enter your Totalmark");
		Totalmark=scan.nextFloat();
		System.out.println("name:"+Name);
		System.out.println("Id:"+Id);
		System.out.println("Totalmark:"+Totalmark);
		
		
	}

}
