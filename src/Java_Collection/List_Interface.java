package Java_Collection;

import java.util.ArrayList;
import java.util.List;

public class List_Interface {

	public static void main(String[] args) {
		List<Integer> num = new ArrayList <Integer>();
		num.add(0, 10);
		num.add(1, 17);
		System.out.println(num);
		
		List<Integer> num1 = new ArrayList <Integer>();
		num1.add(100);
		num1.add(120);
		num1.add(140);
		num1.add(150);
		num1.remove(3);
		num1.addAll(3, num);
		System.out.println("Element present at 4th Index is " + num1.get(4));
		System.out.println("Index of 17 is " + num1.indexOf(17));
		System.out.println("Last Index of 17 is " + num1.lastIndexOf(17));
		System.out.println("All Element: "+ num1);
		num1.set(4, 40);
		System.out.println("Replace Element at 4th index " + num1);
		
		List<Integer> num2 = new ArrayList<Integer>();
		num2 = num1.subList(0, 4);
		System.out.println("Full list is " + num2);
		num2 = num1.subList(1, 3);
		System.out.println("Partial list is " + num2);
	}

}
