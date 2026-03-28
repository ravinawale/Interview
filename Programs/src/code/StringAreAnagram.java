package code;

import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringAreAnagram {
	public static void main(String args[]) throws InterruptedException {
		String str = "Ravi avir data five tada";
		System.out.println("Is Anamgram : "+isAnagram(str));
	}
	
	public static boolean isAnagram(String str) {
		long result= Stream.of(str.split(" "))
		.map(ele -> {
			String temp = Stream.of(ele.toLowerCase().split(""))
			.sorted()
			.collect(Collectors.joining());
			return temp;
		})
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet()
		.stream()
		.filter(ele -> ele.getValue() > 1).count();
		return result > 1;
	}
}