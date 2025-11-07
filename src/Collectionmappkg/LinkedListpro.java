package Collectionmappkg;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListpro {

	public static void main(String[] args) {
	LinkedList<Integer>li=new LinkedList<Integer>();
	LinkedList<Integer>li1=new LinkedList<Integer>();
	
	
	li.add(10);
	li.add(20);
	li.add(100);
	li.add(19);
		System.out.println(li);
		//Display random values
		System.out.println(li.get(2));
		
		//Sequentialy
		//for each
		System.out.println("Datas are:");
		for(int i=0; i<li.size(); i++) {
			System.out.println(li.get(i));	
		}
		//while loop
		
		Iterator itr=li.iterator();
		while(itr.hasNext());
		System.out.println(itr.next());
		
		//Remove elements
		li.remove(2);
		System.out.println(li);
		
		
		//add all data 
		li.addAll(li1);
		System.out.println(li1);
		
		
		//remove 
		li.remove(3);
		System.out.println(li);

	}

}
