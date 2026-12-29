package stream;
import java.io.*;
public class uncheck_exception {
	public static void main(String[] args) {
		try {
		int a=10;
		int b=0;
		int d=a/b;
		System.out.println(d);
	}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
}
}



