package collectionmapping;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Framework {

	public static void main(String[] args) {
	 List li=new ArrayList();
	 li.add("sameehana");
	 li.add(10);
	 li.add("jav");
	 li.add("arya");
	 li.add("20");
	 li.add("10");
	 //RANDOMLE ACCCESS
	 System.out.println(li.get(4));
	 
	 //SEQUENTIALY 
	 
	 
	 for(int i=0; i<li.size();i++) {
		 System.out.println(li.get(i));
	 }
	 //REMOVE ELEMETS 
	  li.remove(2);
	  System.out.println(li);
	  
	  
	  //USING WHILE LOOP 
	  
	  Iterator itr =li.iterator();
	  while(itr.hasNext()) {
		  System.out.println(itr.next());
	  }
	  
	  // TODO Auto-generated method stub
	  
	  

	}

}
