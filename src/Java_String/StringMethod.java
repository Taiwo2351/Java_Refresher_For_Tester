package Java_String;

public class StringMethod {

	public static void main(String[] args) {
		String text = "Java is a good ";
		String appendText = "programming language";
		String appendTexts = "programming language";
		// string method:
		//concat - To Concatenate two or more strings
		System.out.println(text.concat(appendText));
		System.out.println(text.concat("universal language"));
		
		//contains - Returns true if the specified character is contained in the string and it is case sensitive
		System.out.println(text.contains("Java"));
		
		//charat - Returns the char value at the specified index
		System.out.println(text.charAt(2));
		 
		 //endswith - Returns true if the specified character ends with the string and it is case sensitive
		 System.out.println(text.endsWith("g"));
		 System.out.println(text.endsWith(" "));
		  //equals  Returns true if the specified character h]equals the specified string and it is case sensitive
		 System.out.println(appendText.equals(appendTexts));
		  
		 // indexof- Return the index within the substring 
		 System.out.println(appendText.indexOf("a"));
		 
		 // lastindexof- Return the index within the last substring 
		 System.out.println(appendText.lastIndexOf("a"));
		 
		 // length - Returns string length
		 System.out.println(appendText.length());
		 
		 //replace - replace old char with a new one
		 
		 System.out.println(text.replace("good", "great"));
		 
		 //split -Split string based on the given regex expression
		 String[] splittedText = text.split(" ");
		 for (int i = 0; i < splittedText.length; i++) {
			 System.out.println(splittedText[i]);
		}
		 
		 //startwith,- Returns true if the specified string start with the provided char 
		 System.out.println(text.startsWith("J"));
		 System.out.println(text.startsWith("a", 1));
		
		 //substring- Returns a string that is a substring of this string
		 System.out.println(text.substring(4));
		 System.out.println(text.substring(4, 10));
		
		 //tochararray- Convert the string ton a new character array 
		 char[] arrayCharr = text.toCharArray();
		 for (int i = 0; i < arrayCharr.length; i++) {
			 System.out.println(arrayCharr[i]);
		}
		 
		 //tolowercase, - string to lower case
		 
		 System.out.println(text.toLowerCase());
		 
		 //touppercase -string to upper case
		 System.out.println(text.toUpperCase());
		 
		 //trim - remove trailing or leading spaces
		 System.out.println(text.trim());

	}

}
