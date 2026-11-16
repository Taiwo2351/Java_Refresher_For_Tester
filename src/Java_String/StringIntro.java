package Java_String;

public class StringIntro {

	public static void main(String[] args) {
		//There are two ways to create String. 1. Using String Literal
		String name = "Idowu Taiwo";
		String name1 = "Idowu Taiwo";
		String name2 = "Taiwo Idowu";
		
		//2.Using String object
		
		String country = new String("Nigeria");
		String country1 = new String("Nigeria");
		System.out.println(name);
		System.out.println(country);
		
		//String Comparison using equals(), this returns either true or false
		System.out.println(name.equals(name1));
		System.out.println(country.equals(country1));
		
		//String Comparison using ==
		System.out.println(name == name1);
		System.out.println(country == country1); // Not applicable for string object as == compare the reference memory
		
		//String Concatenation using +
		System.out.println(name + name1);
		System.out.println(country + country1); 
		
		//String Concatenation using concat
		System.out.println(name.concat(name1).concat(name2));
		System.out.println(country.concat(country1));
	}

}
