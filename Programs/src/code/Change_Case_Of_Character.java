package code;

import java.util.stream.Collectors;

public class Change_Case_Of_Character {
	public static void main(String args[]) throws InterruptedException {
		String str = "RavINdra";
		System.out.println(withStream(str));
		System.out.println(withoutStream(str));
	}

	public static String withStream(String input) {
		return input.chars()
				.mapToObj(c -> {
						char ch = (char) c;
						return Character.isUpperCase(ch) 
								? String.valueOf(Character.toLowerCase(ch))
								: String.valueOf(Character.toUpperCase(ch));
				}).collect(Collectors.joining());
	}
	
	public static String withoutStream(String input) {
		StringBuilder sb = new StringBuilder();
		for (char ch : input.toCharArray()) {
		    sb.append(Character.isUpperCase(ch)
		            ? Character.toLowerCase(ch)
		            : Character.toUpperCase(ch));
		}
		return sb.toString();
	}
}
