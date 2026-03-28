package code;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MoveZeroesToRight {
	
	public static void main(String args[]) {
		int[] arr = {0, 1, 0, 3, 12};
		System.out.println(Arrays.toString(byStream(arr)));
	}
	
	public static int[] byStream(int[] arr) {
		int toArray[] = IntStream.of(arr).filter(ele -> ele != 0).toArray();
		return Arrays.copyOf(toArray, arr.length);
	}
	
	public static void moveZeroes(int[] arr) {
        int insertPos = 0;
        // move insert element 
        for (int ele : arr) {
        	if(ele !=0) {
        		arr[insertPos] = ele;
        		insertPos++;
        	}
		}
        
        for (int i = insertPos; i < arr.length; i++) {
        	arr[i] =0;
		}
   }
}
