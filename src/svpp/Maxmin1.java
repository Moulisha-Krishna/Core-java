package svpp;
import java.util.*;
public class Maxmin1 {
public static void main(String[]args) {
	List<Integer> number=Arrays.asList(50,39,30,40);
	int min=number.stream()
			.min(Integer::compareTo)
			.orElseThrow();
	System.out.println(min);
	int mix=number.stream()
			.max(Integer::compareTo)
			.orElseThrow();
	System.out.println(mix);
}
}
