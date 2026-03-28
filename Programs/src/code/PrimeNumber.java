package code;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

//Done
public class PrimeNumber {
	public static void main(String[] args) {
        System.out.println("Prime : "+IntStream.range(1, 100)
        .mapToObj(num -> num)
        .filter(num -> isPrime(num))
        .collect(Collectors.toList()));
    }
	public static boolean isPrime(int number) {
		for (int i = 2; i <= Math.sqrt(number); i++) {
			if(number % i == 0) {
				return false;
			}
		}
		return true;
	}
}