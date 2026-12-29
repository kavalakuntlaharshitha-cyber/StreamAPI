package stream;
import java.util.function.Consumer;
public class comsumer_function {
	static void display(String name) {
		System.out.println(name);
	}
	public static void main(String[] args) {
		Consumer<String> c=comsumer_function::display;
		c.accept("java");
	}

}
