package code;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindNumberStartWithOne {

	public static void main(String[] args) {
		 List<Integer> myList = Arrays.asList(10,15,8,49,25,98,32);
		 System.out.println("Number Start With ===> "+findNumberStartWith(myList,"4"));
	}
	
	public static List<Integer> findNumberStartWith(List<Integer> input,String startWith){
		return input.stream()
		.filter(num -> String.valueOf(num).startsWith(startWith))
		.collect(Collectors.toList());
	}
}
