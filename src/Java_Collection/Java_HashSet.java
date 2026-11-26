package Java_Collection;

import java.util.HashSet;
import java.util.Iterator;

public class Java_HashSet {

	public static void main(String[] args) {
		//HashSet is not ordered
		
		HashSet<String> hash = new HashSet<String>();
		hash.add("Nigeria");
		hash.add("Tester");
		hash.add("FCMB");
		hash.add("NGN");
		System.out.println(hash);
		hash.remove("Tester");
		System.out.println("Is set contains the word Tester " + hash.contains("Tester"));
		System.out.println("Is set contains the word FCMB " + hash.contains("FCMB"));
		
		Iterator<String> itr = hash.iterator();
		while (itr.hasNext()) {
			String i = itr.next();
			System.out.println(i);
			
		}

	}

}
