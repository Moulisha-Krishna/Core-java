package svpp;
import java.util.function.Consumer;
public class Conjum {
	static void display(String name) {
		System.out.println(name);
	}
public static void main(String[]args) {
	Consumer<String> c=Conjum::display;
	c.accept("java");
}
}