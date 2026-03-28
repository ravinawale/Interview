package code;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CountNumberOfOccuranceOfDigit {
	public static void main(String args[]) throws InterruptedException {
		int num = 2342342;
		System.out.println("Number of count : "+getOccurances(num));
		System.out.println("Number of count : "+getOccurancesByStream(num));
	}
	
	public static Map getOccurances(int num) {
		Map<Integer,Integer> result = new HashMap<>();
		while(num > 0) {
			int temp = num % 10;
			num = num /10;
			result.put(temp,result.getOrDefault(temp, 0)+1);
		}
		return result;
	}
	
	public static Map getOccurancesByStream(int num) {
		String temp = Integer.toString(num);
		return Stream.of(temp.split(""))
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	}
}
