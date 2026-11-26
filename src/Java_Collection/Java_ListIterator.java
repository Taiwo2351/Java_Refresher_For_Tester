package Java_Collection;

import java.util.ArrayList;
import java.util.ListIterator;

public class Java_ListIterator {

	public static void main(String[] args) {
		ArrayList<Integer> number = new ArrayList<Integer>();
		for (int i = 0; i <= 10; i++) {
				number.add(i);
			}
		System.out.print(number);
		System.out.println();
		
	 ListIterator<Integer> num  = number.listIterator();
	 while (num.hasNext()) {
		int numList = num.next();
		
		System.out.print(numList + " ");
		//System.out.println();
		if(numList % 2 == 0) {
			numList++;
			num.set(numList);
			num.add(numList);
		}
}
	 System.out.println();
	 System.out.println(number);
	
	}

}
