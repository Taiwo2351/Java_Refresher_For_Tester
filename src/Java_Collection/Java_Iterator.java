package Java_Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Java_Iterator {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<Integer>();
		for (int i = 0; i < 10; i++) {
			num.add(i);
		}
		System.out.println(num);
		
		Iterator<Integer> numList = num.iterator();
		
		while (numList.hasNext()) {
			int numLists = numList.next();
			System.out.print(numLists + " ");
			
			if(numLists % 2 != 0) {
				numList.remove();
			}
			
		}
		
		System.out.println();
		System.out.println("Elements after remove operation:");
		
		Iterator<Integer> numList2 = num.iterator();
		while (numList2.hasNext()) {
			System.out.print(numList2.next() + " ");
			
		}
		
		
	}

}

