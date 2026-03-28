package code;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateInList {

	public static void main(String[] args) {
		List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
		System.out.println("Duplicate => "+getDuplicateWithCount(myList));
		System.out.println("Duplicate => "+getDuplicate(myList));
	}
	
	public static List<Entry<Integer, Long>> getDuplicateWithCount(List<Integer> myList){
		return myList.stream()
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.filter(entry -> entry.getValue()>1)
		.collect(Collectors.toList());
	}
	
	public static List<Integer> getDuplicate(List<Integer> myList){
		Set<Integer> result = new HashSet<>();
		return myList.stream()
		.filter(ele -> !result.add(ele))
		.toList();
	}
}
