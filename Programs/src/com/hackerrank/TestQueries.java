package com.hackerrank;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class TestQueries {

	public static void main(String args[]) {
		List<String> sentence = List.of("bob and alice like to text each other",
										"bob does not like to ski does not like to fall",
										"Alice likes to ski");
		
		List<String> queries = List.of("bob alice","alice","like","non occurrencess"); //0 1 1
		testQuesries(sentence,queries);
	}
	
	public static void testQuesries(List<String> sentences, List<String> queries) {
		List<List<String>>sentenceList = sentences.stream()
		.map(s -> {
			return List.of(s.split(" "));
		}).toList();
		
		List<List> result = queries.stream()
		.map(q -> {
			List queriesList = List.of(q.split(" "));
			return testSentence(sentenceList,queriesList);
		}).toList();
		
		System.out.println("result ==> "+result);
	}
	
	public static List<List<String>> testSentence(List<List<String>>sentenceList, List<String> queries) {
		AtomicInteger counter = new AtomicInteger();
		return sentenceList.stream()
			    .map(s -> {
			    	return s.stream()
			    	.filter(world -> queries.contains(world))
			    	.toList();
			    })
				.toList();
	}
	
	public static List<Integer> applyPattern(String sentence,String query,int index) {
		return Pattern.compile(Pattern.quote(query)) 
		        .matcher(sentence)  
		        .results()      
		        .map(MatchResult::start)
		        .map(e -> index)
		        .collect(Collectors.toList());
	}
}
