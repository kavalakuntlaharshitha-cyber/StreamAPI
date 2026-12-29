package stream;
import java.util.*;
public class MIN_MAX_Method {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(50,20,2,4);
		int min=number.stream()
		.min(Integer::compareTo)
		.orElseThrow();
		System.out.println(min);
		int max=number.stream()
				.max(Integer::compareTo)
				.orElseThrow();
				System.out.println(max);
	}

}
