package code;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NumberOfWorldInString {

	public static void main(String[] args) {
		String input = "This this is is done by Saket Saket";
		System.out.println("" + byHashMap(input));
		System.out.println("" + byStream(input));
	}

	public static Map<String, Integer> byHashMap(String input) {
		HashMap<String, Integer> result = new HashMap<>();
		String[] data = input.split(" ");

		for (int i = 0; i < data.length; i++) {
			result.put(data[i], result.getOrDefault(data[i], 0) + 1);
		}
		return result;
	}

	public static Map<String, Long> byStream(String input) {
		return Arrays.asList(input.split(" ")).stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	}
}
