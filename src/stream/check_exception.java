package stream;
import java.io.*;
public class check_exception {
	public static void main(String[] args) {
		try {
			FileReader file=new FileReader("student.txt");
			System.out.println("file open by harshitha");
			file.close();
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}

}
