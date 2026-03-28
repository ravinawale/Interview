package code;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindMaxInArray {
	public static void main(String[] args) {
		List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
		
		System.out.println("Max Element : "+getMaxWithCompare(myList));
		System.out.println("Max Element : "+getMax(myList));
		System.out.println("Max Element : "+getMaxByReverseOrder(myList));
	}
	
	public static int getMaxWithCompare(List<Integer> myList) {
		return myList.stream()
				  .max(Integer::compare)
				  .get();
	}
	
	public static int getMax(List<Integer> myList) {
		return myList.stream()
		.sorted((v1,v2) -> v2.intValue() - v1.intValue() )
		.findFirst()
		.get();
	}
	
	public static int getMaxByReverseOrder(List<Integer> myList) {
		return myList.stream()
		.sorted(Comparator.reverseOrder())
		.findFirst()
		.get();
	}
}
