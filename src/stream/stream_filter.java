/*package stream;
import java.util.*;
public class stream_filter {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(10,20,30,40,45);
		number.stream()
		.filter(n->n>25)
		.forEach(System.out::println);
	}

}*/
/*package stream;
import java.util.*;
import java.util.stream.Collectors;
public class stream_filter {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(10,20,30,40,45);
        String result=number.stream()
        		.filter(n->n>25)
        		.map(String::valueOf)
        		.collect(Collectors.joining(" "));
        System.out.println(result);
	}
}*/
package stream;
import java.util.stream.*;
public class stream_filter{
	public static void main(String[] args) {
		Stream<String> s=Stream.of("java","react","flutter");
		s.forEach(System.out::println);
		
	}
}

