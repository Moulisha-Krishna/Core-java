package svpp;
import java.util.stream.*;
public class Stream11 {
	public static void main(String[]args) {
		Stream.generate(()->"java")
		.limit(3)
		.forEach(System.out::println);
	}
	}

