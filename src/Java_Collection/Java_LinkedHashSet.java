package Java_Collection;


import java.util.Iterator;
import java.util.LinkedHashSet;

public class Java_LinkedHashSet {

	public static void main(String[] args) {
		// LinkedHahSet is Ordered
		LinkedHashSet<String> lHash = new LinkedHashSet<String>();
		lHash.add("Nigeria");
		lHash.add("Tester");
		lHash.add("FCMB");
		lHash.add("NGN");
		System.out.println(lHash);
		lHash.remove("Tester");
		System.out.println("Is set contains the word Tester " + lHash.contains("Tester"));
		System.out.println("Is set contains the word FCMB " + lHash.contains("FCMB"));
		
		Iterator<String> itr = lHash.iterator();
		while (itr.hasNext()) {
			String i = itr.next();
			System.out.println(i);

	}

}
}
