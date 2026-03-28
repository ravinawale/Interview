package code;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindDuplicateInString {

	public static void main(String[] args) {
       
	   String str = new String("Sakkett");
       char[] chars = str.toCharArray();
       
       for (int i=0; i<str.length();i++) {
           for(int j=i+1; j<str.length();j++) {
              if (chars[i] == chars[j]) {
                   System.out.println(chars[j]);
               }
           }
       }
       
       System.out.println(" ===> "+findDupBySet(Stream.of(str.split(""))));
       System.out.println(" ===> "+findDupByStreamGrouping(Stream.of(str.split(""))));
	}
	
	public static <T> Set<T> findDupBySet(Stream<T> stream) {
		Set<T> items = new HashSet<>();
		return stream
	            .filter(n -> !items.add(n))
	            .collect(Collectors.toSet());
	}
	
	public static List findDupByStreamGrouping(Stream<String> stream) {
		return stream.collect( Collectors.groupingBy( Function.identity(), Collectors.counting() ) )
				   .entrySet()
				   .stream()
				   .filter( p -> p.getValue() > 1 )
				   .collect(Collectors.toList());
	}
}
