package com.hackerrank;

import java.util.Comparator;
import java.util.List;

public class ProductSuggetion {
	
	public static void main(String args[]) {
		List<String> products = List.of("carpet","cart","car","camera","crate");
		String search = "camera";
		System.out.println(getProductSuggession(products,search));
	}
	
	static public List<List<String>> getProductSuggession(List<String> products,String search) {
		StringBuilder st = new StringBuilder();
		return List.of(search.split("")).stream()
		.map(s -> {
			st.append(s);
			return products.stream()
				   .filter(p -> p.startsWith(st.toString()))
				   .sorted(Comparator.naturalOrder())
				   .limit(3)
				   .toList();
		})
		.toList();
	}
}
