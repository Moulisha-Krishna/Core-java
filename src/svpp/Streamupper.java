package svpp;
import java.util.*;
public class Streamupper {
	public static void main(String[]args) {
List<String> names=Arrays.asList("java","python","map");
names.stream()
.map(String::toUpperCase)
.forEach(System.out::println);
}
}
