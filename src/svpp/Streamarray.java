package svpp;
import java.util.stream.*;
import java.util.*;
public class Streamarray {
	public static void main(String[]args) {
List<Integer> numbers=Arrays.asList(10,15,20,30,25,40,55);
numbers.stream()
.filter(n -> n%2 == 0)
.forEach(System.out::println);
}
}
