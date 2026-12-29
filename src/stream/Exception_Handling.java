package stream;

public class Exception_Handling {
	public static void main(String[] args) {
		try {
			int a=10;
			int b=2;
			int r=a/b;
			System.out.println(r);
		}
		catch(Exception e) {
			System.out.println("can't divide by zero");
			System.out.println(e.getMessage());
		}
	}

}
