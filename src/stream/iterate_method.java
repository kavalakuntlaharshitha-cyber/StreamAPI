package stream;
import java.util.stream.*;
public class iterate_method {
	public static void main(String[] args) {
		Stream.iterate(1, n->n+1)
		.limit(100)
		.forEach(System.out::println);
	}

}
