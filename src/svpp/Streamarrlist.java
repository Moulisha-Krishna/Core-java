package svpp;
import java.util.*;
public class Streamarrlist {
		public static void main(String[]args) {
	List<Integer> num=Arrays.asList(10,30,30,10,40,50);
	num.stream()
	.distinct()
	.forEach(System.out::println);
	}
	}

