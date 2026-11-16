package Java_ExceptionHandling;

public class NestedException {

	public static void main(String[] args) {
		try {
			System.out.println(5/2);
			try {
				String text = "Taiwo";
				System.out.println(text.length());
			} catch (NullPointerException e) {
				System.out.println("Text can't be null");
			}
			try {
				int[] numbers = new int[5];
				System.out.println(numbers[10]);
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
		} catch (ArithmeticException e) {
			System.out.println("Can't be divisible by zero");
		}finally {
			System.out.println("Always execute");
		}
		
	}

	
	}

