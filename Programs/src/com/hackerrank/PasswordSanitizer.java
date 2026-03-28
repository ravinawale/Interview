package com.hackerrank;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PasswordSanitizer {
	public static void main(String[] args) {
		List<String> pass = Arrays.asList("p@c1", "pass@123", "word@321", "worldpass", "987345");
		System.out.println(filter(pass));
	}

	public static String filter(List<String> pass) {
		return pass.stream().filter(ele -> isValidPassword(ele)).collect(Collectors.joining(" "));
	}

	static boolean isValidPassword(String password) {
		boolean result = false;
		try {
			if (password != null) {
				String MIN_LENGTH = "8";
				String MAX_LENGTH = "20";

				String ONE_DIGIT = "(?=.*[0-9])";
				String LETTER = "(?=.*[aA-zZ])";
				String MIN_MAX_CHAR = ".{" + MIN_LENGTH + "," + MAX_LENGTH + "}";

				String PATTERN = ONE_DIGIT + LETTER + MIN_MAX_CHAR;
				result = password.matches(PATTERN);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return result;
	}
}
