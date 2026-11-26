package Java_Collection;

import java.util.LinkedList;

public class Java_LinkedList {

	public static void main(String[] args) {
		LinkedList list = new LinkedList ();
		list.add(12);
		list.add("Sean Paul");
		list.add("Nigeria");
		list.add(45);
		list.add(60);
		System.out.println(list);
		list.addFirst("Tester");
		list.addLast("QA");
		System.out.println(list);

	}

}
