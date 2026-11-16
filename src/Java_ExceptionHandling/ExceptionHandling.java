package Java_ExceptionHandling;

public class ExceptionHandling {

	public static void main(String[] args) {
		
		try { 
			int firstValue = 10;
			int result = firstValue/0;
			System.out.println(result);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Use a valid number");
			System.out.println("Reason for error: " + e.getMessage());
		}
		
		try { 
			String text = null;
			int textLength = text.length();
			System.out.println(textLength);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Use a valid text");
			System.out.println("Reason for error: " + e.getMessage());
		}
		
	}

}
