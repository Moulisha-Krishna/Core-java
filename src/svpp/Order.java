package svpp;
import java.util.*;
public class Order {
public static void main(String[]args) {
	List<Integer> number=Arrays.asList(8,4,6,22,2,9,1);
	number.stream()
	.sorted()
	.forEach(System.out::println);
	System.out.println("/n");
	number.stream()
	.sorted(Comparator.reverseOrder())
	.forEach(System.out::println);
}
}
