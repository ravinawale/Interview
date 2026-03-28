package code;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class SortHashMapByValue {

	public static void main(String[] args) {
		Map<String,String> map = new HashMap<>();
		map.put("e", "aa");
		map.put("a", "bb");
		map.put("b", "dd");
		map.put("d", "ff");
		map.put("c", "tt");
		map.put("f", "gg");
		
		System.out.println(map);

		map.entrySet().stream().sorted(Comparator.comparing(Map.Entry::getValue)).forEach(System.out::println);
		map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);
	}
}