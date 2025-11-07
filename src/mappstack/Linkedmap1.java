package mappstack;


import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class Linkedmap1 {

	public static void main(String[] args) {
		
		LinkedHashMap<Integer,String>ob=new LinkedHashMap<Integer,String>();
		
		ob.put(1, "sameehana");
		ob.put(10, "jony");
		ob.put(6, "java");
		ob.put(3, "akhil");
		
		System.out.println(ob);
		System.out.println(ob.get(10));

		
		//using while loop & converting map to set 
		
		Set mapset=ob.entrySet();
		Iterator itr=mapset.iterator();
		while(itr.hasNext()) {
			Map.Entry entry =(Entry) itr.next();
			System.out.println(entry.getKey()+" "+entry.getValue());
			
		}
}




	}


