package com.hackerrank;

import java.util.stream.IntStream;

public class FizzBuzzProgram {
	public static void main(String args[]) {
		int n=10;
		IntStream.range(1, n).boxed().map(ele -> {
			if((ele%3==0) && (ele%3==5)) {
				return ele+" => FizzBuzz";
			}else if((ele%3 == 0)) {
				return ele+" => Fizz";
			}else if((ele%5 == 0)) {
				return ele+" => Buzz";
			}else {
				return ele+"";
			}
		}).forEach(num -> System.out.println(num));
	}
}