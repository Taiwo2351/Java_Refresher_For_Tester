package Java_String;

public class Java_StringBuffer {

	public static void main(String[] args) {
		//StringBuffer is use to modify String
		StringBuffer name = new StringBuffer("Taiwo");
		StringBuffer fullName = name.append(" Idowu");
		System.out.println(fullName);
		System.out.println(name.insert(5, " John"));
		System.out.println(name.replace(0, 5, "Timmy"));	
		System.out.println(name.delete(0, 5));
		System.out.println(name.reverse());

	}

	
}
