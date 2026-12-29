package stream;
import java.util.stream.*;
public class String_Generic {
	public static void main(String[] args) {
		Stream.generate(()->"harshi")
		.limit(5)
		.forEach(System.out::println);
	}
}
