package Java_Collection;
import java.util.Iterator;
import java.util.TreeSet;

public class TreeSet_Java {

	public static void main(String[] args) {
		TreeSet<String> tset = new TreeSet<String>();
		tset.add("Nigeria");
		tset.add("Tester");
		tset.add("FCMB");
		tset.add("NGN");
		System.out.println(tset);
		System.out.println("First Element of TreeSet is: " + tset.first());
		System.out.println("Last Element of TreeSet is: " + tset.last());
		tset.remove("Tester");
		System.out.println("Is set contains the word Tester " + tset.contains("Tester"));
		System.out.println("Is set contains the word FCMB " + tset.contains("FCMB"));
		
		Iterator<String> itr = tset.iterator();
		while (itr.hasNext()) {
			String i = itr.next();
			System.out.println(i);

	}

}
}
