package code;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//Done 
public class PalindromeNumber {

	public static void main (String[] args) {
		String original="nitin";
        String reverse =  new StringBuilder(original).reverse().toString();
		
        if(original.equals(reverse)) 
            System.out.println("The number is palindrome");
        else
            System.out.println("The number is not a palindrome");
        
        if(isPalindrome(original)) 
            System.out.println("The number is palindrome");
        else
            System.out.println("The number is not a palindrome");
    }
	
	public static boolean isPalindrome(String original) {
		int start = 0 ;
		int last = original.length() -1;
		
		while(start < last) {
			if(original.charAt(start) != original.charAt(last)) {
				return false;
			}
			start++;
			last--;
		}
		return true;
	}
	
	public static List<String> isPal(List<String> data) {
		return data.stream()
		.filter(ele -> {
			 return IntStream.range(0, ele.length() / 2)
		                .allMatch(i -> ele.charAt(i) == ele.charAt(ele.length() - i - 1));
		})
		.collect(Collectors.toList());
	}
}
