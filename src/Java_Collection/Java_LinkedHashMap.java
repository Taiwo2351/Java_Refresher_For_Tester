package Java_Collection;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class Java_LinkedHashMap {

	public static void main(String[] args) {
		LinkedHashMap<String, Integer> hashM = new LinkedHashMap<String, Integer>();
		hashM.put("NGN", 65);
		hashM.put("CMR", 45);
		hashM.put("USA", 125);
		hashM.put("GER", 75);
		System.out.println(hashM);
		hashM.remove("GER", 75);
		System.out.println(hashM);
		System.out.println("Size of the HashMap " + hashM.size());
		System.out.println("Is HashMap Empty: " + hashM.isEmpty());
		
		if(hashM.containsKey("NGN")) {
			System.out.println("Nigeria age is: " + hashM.get("NGN"));
		}
		

	}

}
