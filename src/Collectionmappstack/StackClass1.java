package Collectionmappstack;

import java.util.Stack;

public class StackClass1 {
	public static void main(String[] args) {
		Stack li=new Stack();
		//inserting elements
		li.push("sameehana");
		li.push("seetha");
		li.push("adithya");
		li.push("nisnaya");
		 System.out.println(li);
		 li.pop();
		 System.out.println("top element:"+(li.peek()));
		 
		 li.push(10);
		 li.push(40);
		 
		 for (int i=0; i<li.size(); i++ ) {
			 System.out.println(li.get(i));
		 }
		 
		 
	}
}
		 
		 


