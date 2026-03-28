package code;

import java.util.Arrays;

public class MoveZeroesToLeft {
	
	public static void main(String args[]) {
		int[] arr = {0, 1, 0, 3, 12};
		moveZeroesLeft(arr);
		System.out.println(Arrays.toString(arr));
	}
	
	public static void moveZeroesLeft(int[] arr) {
		int left = arr.length -1;
		
		for (int  i = arr.length -1 ; i > 0 ; i--) {
			if(arr[i] != 0) {
				arr[left] = arr[i];
				left--;
			}
		}
		
		while(left > 0) {
			arr[left] = 0;
			left--;
		}
	}
}
