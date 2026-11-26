package Java_Collection;

import java.util.Enumeration;
import java.util.Vector;

public class Java_Enumeration {

	public static void main(String[] args) {
		Vector<Integer> num = new Vector<Integer>();
		
		for (int i = 0; i < 10; i++) {
			num.add(i);
			}
		System.out.println(num);

		Enumeration<Integer> e = num.elements();
		while (e.hasMoreElements()) {
			int i = e.nextElement();
			System.out.print(i + " ");
			
		}
			
		Vector<String> universities = new Vector<String>();
		universities.add("OOU");
		universities.add("OAU");
		universities.add("UI");
		universities.add("UNILAG");
		System.out.println();
		System.out.println(universities);
		
		Enumeration<String> uni = universities.elements();
		while (uni.hasMoreElements()) {
			String uniList = uni.nextElement();
			System.out.print(uniList + " ");
		}
		
	}

}
