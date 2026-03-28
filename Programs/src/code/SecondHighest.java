package code;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighest {

	public static void main(String[] args) {
		int arr[] = { 12, 2, 18, 3, 13, 15, 50, 45 };
		System.out.println("Second Highest : "+findSecondHighest(arr));
		System.out.println("Second Highest : "+findSecondHighestByStream(arr));
	}

	public static Integer findSecondHighestByStream(int arr[]) {
		return Arrays.stream(arr)
				.boxed()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst().get();
	}

	public static int findSecondHighest(int arr[]) {
		int high = 0;
		int secondHigh = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > high) {
				secondHigh = high;
				high = arr[i];
			} else if (arr[i] > secondHigh) {
				secondHigh = arr[i];
			}
		}
		return secondHigh;
	}
}
