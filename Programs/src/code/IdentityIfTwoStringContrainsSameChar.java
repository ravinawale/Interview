package code;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;


public class IdentityIfTwoStringContrainsSameChar {

	public static void main(String[] args) {
		String FIRST ="RACEF";
		String SECIND = "ECAR";
		
		String s1 = Arrays.stream(FIRST.split(""))
					.sorted()
					.collect(Collectors.joining(""));
		
		String s2 = Arrays.stream(SECIND.split(""))
					.sorted()
					.collect(Collectors.joining(""));
		
		if(s1.equals(s2)) {
			System.out.println("Contrainning same characters ");
		}else {
			System.out.println("Not contrainig same characters ");
		}
		
		System.out.println(hasSameChar("RACE","ECAR"));
		System.out.println(sameChars("RACE","ECAR"));
	}
	
	public static boolean hasSameChar(String s1, String s2) {
	  Set<String> data1 = new HashSet<String>(Arrays.asList(s1.split("")));
	  Set<String> data2 = new HashSet<String>(Arrays.asList(s2.split("")));
		
	  long count = data1.stream()
	  	   .filter(e -> !data2.contains(e))
	  	   .count();
	  
	  return count>0 ? false :true;
	}
	
	private static boolean sameChars(String firstStr, String secondStr) {
		  char[] first = firstStr.toCharArray();
		  char[] second = secondStr.toCharArray();
		  Arrays.sort(first);
		  Arrays.sort(second);
		  return Arrays.equals(first, second);
   }
	
}
